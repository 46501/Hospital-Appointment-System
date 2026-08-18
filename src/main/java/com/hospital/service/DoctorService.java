package com.hospital.service;

import com.hospital.entity.Doctor;
import com.hospital.exception.ResourceNotFoundException;
import com.hospital.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public Doctor createDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public Doctor getDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with ID: " + id));
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Doctor updateDoctor(Long id, Doctor doctorDetails) {
        Doctor existing = getDoctorById(id);
        existing.setName(doctorDetails.getName());
        existing.setSpecialization(doctorDetails.getSpecialization());
        existing.setExperience(doctorDetails.getExperience());
        existing.setIsAvailable(doctorDetails.getIsAvailable());
        existing.setConsultationFee(doctorDetails.getConsultationFee());
        return doctorRepository.save(existing);
    }

    public void deleteDoctor(Long id) {
        Doctor doctor = getDoctorById(id);
        doctorRepository.delete(doctor);
    }
}
