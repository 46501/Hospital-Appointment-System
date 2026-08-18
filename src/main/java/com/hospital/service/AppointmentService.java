package com.hospital.service;

import com.hospital.dsa.AppointmentHistoryStack;
import com.hospital.dsa.EmergencyPriorityQueue;
import com.hospital.dsa.PatientQueue;
import com.hospital.entity.Appointment;
import com.hospital.entity.AppointmentPriority;
import com.hospital.entity.AppointmentStatus;
import com.hospital.entity.Doctor;
import com.hospital.entity.Patient;
import com.hospital.exception.DuplicateResourceException;
import com.hospital.exception.InvalidOperationException;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientService patientService;
    private final DoctorService doctorService;
    
    // DSA integrations
    private final EmergencyPriorityQueue emergencyQueue;
    private final PatientQueue normalQueue;
    private final AppointmentHistoryStack historyStack;

    @Transactional
    public Appointment bookAppointment(Appointment appointment, Long patientId, Long doctorId) {
        Patient patient = patientService.getPatientById(patientId);
        Doctor doctor = doctorService.getDoctorById(doctorId);

        // Validation: duplicate appointment for same doctor at same time
        List<Appointment> existing = appointmentRepository.findByDoctorIdAndDateAndTime(
                doctorId, appointment.getDate(), appointment.getTime());
        
        if (!existing.isEmpty()) {
            boolean hasActive = existing.stream().anyMatch(a -> 
                a.getStatus() == AppointmentStatus.WAITING || a.getStatus() == AppointmentStatus.CONFIRMED
            );
            if (hasActive) {
                throw new DuplicateResourceException("Doctor already has an appointment at this time.");
            }
        }

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setStatus(AppointmentStatus.WAITING);
        appointment.setBookingTime(LocalDateTime.now());
        
        // Auto-detect priority from patient if not set
        if (appointment.getPriority() == null) {
             appointment.setPriority(patient.getEmergencyStatus() ? AppointmentPriority.EMERGENCY : AppointmentPriority.NORMAL);
        }

        Appointment saved = appointmentRepository.save(appointment);
        
        // Push to appropriate queue
        if (saved.getPriority() == AppointmentPriority.NORMAL) {
            normalQueue.addAppointment(saved);
        } else {
            emergencyQueue.addAppointment(saved);
        }

        return saved;
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public Appointment getAppointmentById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with ID: " + id));
    }

    @Transactional
    public Appointment updateAppointmentStatus(Long id, AppointmentStatus status) {
        Appointment appointment = getAppointmentById(id);
        
        if (appointment.getStatus() == AppointmentStatus.COMPLETED && status == AppointmentStatus.CANCELLED) {
            throw new InvalidOperationException("Cannot cancel a completed appointment.");
        }
        if (appointment.getStatus() == AppointmentStatus.CANCELLED && status == AppointmentStatus.COMPLETED) {
            throw new InvalidOperationException("Cannot complete a cancelled appointment.");
        }

        AppointmentStatus oldStatus = appointment.getStatus();
        appointment.setStatus(status);
        Appointment saved = appointmentRepository.save(appointment);
        
        // Remove from queues if cancelled or completed
        if (status == AppointmentStatus.CANCELLED || status == AppointmentStatus.COMPLETED) {
            emergencyQueue.removeAppointment(appointment);
            normalQueue.removeAppointment(appointment);
            
            // Push to history stack
            historyStack.push(appointment);
        }
        
        return saved;
    }
    
    @Transactional
    public void deleteAppointment(Long id) {
        Appointment app = getAppointmentById(id);
        emergencyQueue.removeAppointment(app);
        normalQueue.removeAppointment(app);
        appointmentRepository.delete(app);
    }
}
