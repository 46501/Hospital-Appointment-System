package com.hospital.dsa;

import com.hospital.entity.Appointment;
import com.hospital.entity.Doctor;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;

@Component
public class Sorter {

    public List<Doctor> sortDoctorsByExperience(List<Doctor> doctors, boolean descending) {
        List<Doctor> sortedList = new ArrayList<>(doctors);
        Comparator<Doctor> comp = Comparator.comparingInt(Doctor::getExperience);
        if (descending) {
            comp = comp.reversed();
        }
        sortedList.sort(comp);
        return sortedList;
    }

    public List<Doctor> sortDoctorsByFee(List<Doctor> doctors, boolean descending) {
        List<Doctor> sortedList = new ArrayList<>(doctors);
        Comparator<Doctor> comp = Comparator.comparingDouble(Doctor::getConsultationFee);
        if (descending) {
            comp = comp.reversed();
        }
        sortedList.sort(comp);
        return sortedList;
    }

    public List<Appointment> sortAppointmentsByPriority(List<Appointment> appointments) {
        List<Appointment> sortedList = new ArrayList<>(appointments);
        sortedList.sort(Comparator.comparingInt((Appointment a) -> a.getPriority().getValue())
                                  .thenComparing(Appointment::getBookingTime));
        return sortedList;
    }
    
    public List<Appointment> sortAppointmentsByDate(List<Appointment> appointments, boolean descending) {
        List<Appointment> sortedList = new ArrayList<>(appointments);
        Comparator<Appointment> comp = Comparator.comparing(Appointment::getDate)
                                                 .thenComparing(Appointment::getTime);
        if (descending) {
            comp = comp.reversed();
        }
        sortedList.sort(comp);
        return sortedList;
    }
}
