package com.hospital.config;

import com.hospital.entity.Appointment;
import com.hospital.entity.AppointmentPriority;
import com.hospital.entity.Doctor;
import com.hospital.entity.Patient;
import com.hospital.service.AppointmentService;
import com.hospital.service.DoctorService;
import com.hospital.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final PatientService patientService;
    private final DoctorService doctorService;
    private final AppointmentService appointmentService;

    @Override
    public void run(String... args) throws Exception {
        // Only load data if database is empty
        if (!doctorService.getAllDoctors().isEmpty()) {
            return;
        }

        // Seed Doctors
        Doctor d1 = doctorService.createDoctor(new Doctor(null, "Dr. Alice Smith", "Cardiologist", 15, true, 500.0));
        Doctor d2 = doctorService.createDoctor(new Doctor(null, "Dr. Bob Johnson", "Neurologist", 10, true, 800.0));
        Doctor d3 = doctorService.createDoctor(new Doctor(null, "Dr. Carol White", "Orthopedic", 8, true, 400.0));
        Doctor d4 = doctorService.createDoctor(new Doctor(null, "Dr. David Brown", "General Physician", 5, true, 300.0));
        Doctor d5 = doctorService.createDoctor(new Doctor(null, "Dr. Eve Davis", "Pediatrician", 12, true, 450.0));

        // Seed Patients
        Patient p1 = patientService.createPatient(new Patient(null, "John Doe", 45, "Male", "1234567890", "john@example.com", "Chest Pain", true));
        Patient p2 = patientService.createPatient(new Patient(null, "Jane Smith", 30, "Female", "0987654321", "jane@example.com", "Routine Checkup", false));
        Patient p3 = patientService.createPatient(new Patient(null, "Tom Hanks", 55, "Male", "1112223333", "tom@example.com", "Severe Headaches", true));
        Patient p4 = patientService.createPatient(new Patient(null, "Emma Watson", 28, "Female", "4445556666", "emma@example.com", "Knee Pain", false));
        Patient p5 = patientService.createPatient(new Patient(null, "Bruce Wayne", 35, "Male", "7778889999", "bruce@example.com", "Heart Attack", true));
        Patient p6 = patientService.createPatient(new Patient(null, "Clark Kent", 33, "Male", "5551112222", "clark@example.com", "Fever", false));
        Patient p7 = patientService.createPatient(new Patient(null, "Diana Prince", 29, "Female", "3334445555", "diana@example.com", "Migraine", false));
        Patient p8 = patientService.createPatient(new Patient(null, "Barry Allen", 25, "Male", "2223334444", "barry@example.com", "Fracture", true));

        // Seed Appointments
        Appointment a1 = new Appointment();
        a1.setDate(LocalDate.now());
        a1.setTime(LocalTime.of(10, 0));
        a1.setProblem("Chest Pain Evaluation");
        a1.setPriority(AppointmentPriority.EMERGENCY);
        appointmentService.bookAppointment(a1, p1.getId(), d1.getId());

        Appointment a2 = new Appointment();
        a2.setDate(LocalDate.now());
        a2.setTime(LocalTime.of(11, 0));
        a2.setProblem("General Checkup");
        a2.setPriority(AppointmentPriority.NORMAL);
        appointmentService.bookAppointment(a2, p2.getId(), d4.getId());

        Appointment a3 = new Appointment();
        a3.setDate(LocalDate.now());
        a3.setTime(LocalTime.of(9, 0));
        a3.setProblem("Heart Attack Emergency");
        a3.setPriority(AppointmentPriority.CRITICAL_EMERGENCY);
        appointmentService.bookAppointment(a3, p5.getId(), d1.getId());

        Appointment a4 = new Appointment();
        a4.setDate(LocalDate.now());
        a4.setTime(LocalTime.of(14, 0));
        a4.setProblem("Migraine");
        a4.setPriority(AppointmentPriority.HIGH_PRIORITY);
        appointmentService.bookAppointment(a4, p7.getId(), d2.getId());
        
        Appointment a5 = new Appointment();
        a5.setDate(LocalDate.now());
        a5.setTime(LocalTime.of(15, 0));
        a5.setProblem("Severe Headaches");
        a5.setPriority(AppointmentPriority.EMERGENCY);
        appointmentService.bookAppointment(a5, p3.getId(), d2.getId());

        Appointment a6 = new Appointment();
        a6.setDate(LocalDate.now());
        a6.setTime(LocalTime.of(16, 0));
        a6.setProblem("Fever and cold");
        a6.setPriority(AppointmentPriority.NORMAL);
        appointmentService.bookAppointment(a6, p6.getId(), d4.getId());

        Appointment a7 = new Appointment();
        a7.setDate(LocalDate.now());
        a7.setTime(LocalTime.of(17, 0));
        a7.setProblem("Broken Leg");
        a7.setPriority(AppointmentPriority.CRITICAL_EMERGENCY);
        appointmentService.bookAppointment(a7, p8.getId(), d3.getId());
        
        System.out.println("Dummy data loaded successfully.");
    }
}
