package com.hospital.controller;

import com.hospital.entity.Appointment;
import com.hospital.entity.Doctor;
import com.hospital.service.DsaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dsa")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class DsaController {

    private final DsaService dsaService;

    @GetMapping("/emergency-queue")
    public ResponseEntity<List<Appointment>> getEmergencyQueue() {
        return ResponseEntity.ok(dsaService.getEmergencyQueue());
    }

    @GetMapping("/normal-queue")
    public ResponseEntity<List<Appointment>> getNormalQueue() {
        return ResponseEntity.ok(dsaService.getNormalQueue());
    }

    @GetMapping("/cancelled-history")
    public ResponseEntity<List<Appointment>> getHistoryStack() {
        return ResponseEntity.ok(dsaService.getHistoryStack());
    }

    @GetMapping("/next-patient")
    public ResponseEntity<Appointment> getNextPatient() {
        Appointment next = dsaService.getNextPatient();
        if (next == null) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(next);
    }

    @GetMapping("/doctors/sorted")
    public ResponseEntity<List<Doctor>> getSortedDoctors(
            @RequestParam(defaultValue = "experience") String by,
            @RequestParam(defaultValue = "false") boolean desc) {
        if ("fee".equalsIgnoreCase(by)) {
            return ResponseEntity.ok(dsaService.getSortedDoctorsByFee(desc));
        }
        return ResponseEntity.ok(dsaService.getSortedDoctorsByExperience(desc));
    }

    @GetMapping("/appointments/sorted")
    public ResponseEntity<List<Appointment>> getSortedAppointments(
            @RequestParam(defaultValue = "priority") String by,
            @RequestParam(defaultValue = "false") boolean desc) {
        if ("date".equalsIgnoreCase(by)) {
            return ResponseEntity.ok(dsaService.getSortedAppointmentsByDate(desc));
        }
        return ResponseEntity.ok(dsaService.getSortedAppointmentsByPriority());
    }
    
    @GetMapping("/graph/shortest-path")
    public ResponseEntity<List<String>> getShortestPath(
            @RequestParam String start, 
            @RequestParam String end) {
        return ResponseEntity.ok(dsaService.getDepartmentShortestPath(start, end));
    }
}
