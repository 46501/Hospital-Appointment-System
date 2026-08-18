package com.hospital.service;

import com.hospital.dsa.AppointmentHistoryStack;
import com.hospital.dsa.DepartmentGraph;
import com.hospital.dsa.EmergencyPriorityQueue;
import com.hospital.dsa.PatientQueue;
import com.hospital.dsa.Sorter;
import com.hospital.entity.Appointment;
import com.hospital.entity.Doctor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DsaService {

    private final EmergencyPriorityQueue emergencyQueue;
    private final PatientQueue normalQueue;
    private final AppointmentHistoryStack historyStack;
    private final Sorter sorter;
    private final DoctorService doctorService;
    private final AppointmentService appointmentService;
    private final DepartmentGraph departmentGraph;

    public List<Appointment> getEmergencyQueue() {
        return emergencyQueue.getAll();
    }

    public List<Appointment> getNormalQueue() {
        return normalQueue.getAll();
    }

    public List<Appointment> getHistoryStack() {
        return historyStack.getAll();
    }

    public Appointment getNextPatient() {
        if (!emergencyQueue.isEmpty()) {
            return emergencyQueue.peekNext();
        } else if (!normalQueue.isEmpty()) {
            return normalQueue.peekNext();
        }
        return null;
    }

    public List<Doctor> getSortedDoctorsByExperience(boolean descending) {
        List<Doctor> doctors = doctorService.getAllDoctors();
        return sorter.sortDoctorsByExperience(doctors, descending);
    }

    public List<Doctor> getSortedDoctorsByFee(boolean descending) {
        List<Doctor> doctors = doctorService.getAllDoctors();
        return sorter.sortDoctorsByFee(doctors, descending);
    }

    public List<Appointment> getSortedAppointmentsByPriority() {
        List<Appointment> apps = appointmentService.getAllAppointments();
        return sorter.sortAppointmentsByPriority(apps);
    }

    public List<Appointment> getSortedAppointmentsByDate(boolean descending) {
        List<Appointment> apps = appointmentService.getAllAppointments();
        return sorter.sortAppointmentsByDate(apps, descending);
    }
    
    public List<String> getDepartmentShortestPath(String start, String end) {
        return departmentGraph.getShortestPathBFS(start, end);
    }
}
