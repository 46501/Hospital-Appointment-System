package com.hospital.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "patients")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer age;

    private String gender;

    @Column(nullable = false)
    private String phone;

    private String email;

    @Column(nullable = false)
    private String disease;

    @Column(name = "emergency_status", nullable = false)
    private Boolean emergencyStatus;

    // A patient can have multiple appointments. Usually we map it, but for simplicity we can just rely on the Appointment side.
    // However, defining the mapping helps in cascade operations if needed.
    // @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    // private List<Appointment> appointments = new ArrayList<>();
}
