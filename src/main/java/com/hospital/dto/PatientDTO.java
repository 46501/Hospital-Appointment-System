package com.hospital.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PatientDTO {
    private Long id;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @NotNull(message = "Age is required")
    @Positive(message = "Age must be positive")
    private Integer age;

    private String gender;

    @NotBlank(message = "Phone cannot be empty")
    private String phone;

    private String email;

    @NotBlank(message = "Disease cannot be empty")
    private String disease;

    @NotNull(message = "Emergency status is required")
    private Boolean emergencyStatus;
}
