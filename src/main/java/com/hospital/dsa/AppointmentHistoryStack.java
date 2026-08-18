package com.hospital.dsa;

import com.hospital.entity.Appointment;
import org.springframework.stereotype.Component;

import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@Component
public class AppointmentHistoryStack {

    // Stack to keep track of cancelled/completed appointments (LIFO)
    private final Stack<Appointment> historyStack = new Stack<>();

    public void push(Appointment appointment) {
        historyStack.push(appointment);
    }

    public Appointment pop() {
        if (!historyStack.isEmpty()) {
            return historyStack.pop();
        }
        return null;
    }

    public Appointment peek() {
        if (!historyStack.isEmpty()) {
            return historyStack.peek();
        }
        return null;
    }

    public boolean isEmpty() {
        return historyStack.isEmpty();
    }
    
    public List<Appointment> getAll() {
        // Return reversed to show top elements first visually
        List<Appointment> list = new ArrayList<>(historyStack);
        java.util.Collections.reverse(list);
        return list;
    }
}
