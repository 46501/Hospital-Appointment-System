package com.hospital.entity;

public enum AppointmentPriority {
    CRITICAL_EMERGENCY(1),
    EMERGENCY(2),
    HIGH_PRIORITY(3),
    NORMAL(4);

    private final int value;

    AppointmentPriority(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
