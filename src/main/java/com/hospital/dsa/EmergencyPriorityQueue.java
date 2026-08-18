package com.hospital.dsa;

import com.hospital.entity.Appointment;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.List;
import java.util.ArrayList;

@Component
public class EmergencyPriorityQueue {

    // Comparator: Higher priority first (lower enum value). If same, earlier booking time first.
    private final PriorityQueue<Appointment> queue = new PriorityQueue<>(
            Comparator.comparingInt((Appointment a) -> a.getPriority().getValue())
                      .thenComparing(Appointment::getBookingTime)
    );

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
        // To maintain order visually, we shouldn't just iterate (iterator doesn't guarantee order).
        // A simple way is to drain to a list, but that destroys the queue.
        // We'll clone it and drain the clone.
        PriorityQueue<Appointment> copy = new PriorityQueue<>(queue);
        List<Appointment> list = new ArrayList<>();
        while (!copy.isEmpty()) {
            list.add(copy.poll());
        }
        return list;
    }
}
