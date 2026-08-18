package com.hospital.dsa;

import com.hospital.entity.Patient;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Collection;

@Component
public class PatientHashMap {

    // Simulating fast lookup (O(1) average time) cache
    private final Map<Long, Patient> patientCache = new HashMap<>();

    public void addPatient(Patient patient) {
        if (patient.getId() != null) {
            patientCache.put(patient.getId(), patient);
        }
    }

    public Patient getPatient(Long id) {
        return patientCache.get(id);
    }

    public void removePatient(Long id) {
        patientCache.remove(id);
    }

    public boolean contains(Long id) {
        return patientCache.containsKey(id);
    }

    public Collection<Patient> getAllCached() {
        return patientCache.values();
    }
    
    public void clear() {
        patientCache.clear();
    }
}
