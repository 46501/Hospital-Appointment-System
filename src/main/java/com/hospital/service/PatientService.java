package com.hospital.service;

import com.hospital.dsa.PatientHashMap;
import com.hospital.entity.Patient;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final PatientHashMap patientHashMap;

    public Patient createPatient(Patient patient) {
        Patient saved = patientRepository.save(patient);
        patientHashMap.addPatient(saved);
        return saved;
    }

    public Patient getPatientById(Long id) {
        // Try getting from DSA HashMap first
        if (patientHashMap.contains(id)) {
            return patientHashMap.getPatient(id);
        }
        
        // Fallback to DB
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + id));
        patientHashMap.addPatient(patient);
        return patient;
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    public Patient updatePatient(Long id, Patient patientDetails) {
        Patient existing = getPatientById(id);
        existing.setName(patientDetails.getName());
        existing.setAge(patientDetails.getAge());
        existing.setGender(patientDetails.getGender());
        existing.setPhone(patientDetails.getPhone());
        existing.setEmail(patientDetails.getEmail());
        existing.setDisease(patientDetails.getDisease());
        existing.setEmergencyStatus(patientDetails.getEmergencyStatus());
        
        Patient updated = patientRepository.save(existing);
        patientHashMap.addPatient(updated); // Update cache
        return updated;
    }

    public void deletePatient(Long id) {
        Patient patient = getPatientById(id);
        patientRepository.delete(patient);
        patientHashMap.removePatient(id);
    }
}
