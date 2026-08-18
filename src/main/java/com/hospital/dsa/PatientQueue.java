package com.hospital.dsa;

import com.hospital.entity.Appointment;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.Queue;
import java.util.List;
import java.util.ArrayList;

@Component
public class PatientQueue {

    // FIFO Queue for regular patients
    private final Queue<Appointment> queue = new LinkedList<>();

    public void addAppointment(Appointment appointment) {
        queue.offer(appointment);
    }

    public Appointment processNext() {
        return queue.poll();
    }
    
    public Appointment peekNext() {
        return queue.peek();
    }

    public boolean removeAppointment(Appointment appointment) {
        return queue.remove(appointment);
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
    
    public List<Appointment> getAll() {
        return new ArrayList<>(queue);
    }
}
