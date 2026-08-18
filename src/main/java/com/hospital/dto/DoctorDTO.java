package com.hospital.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class DoctorDTO {
    private Long id;

    @NotBlank(message = "Doctor name cannot be empty")
    private String name;

    @NotBlank(message = "Specialization cannot be empty")
    private String specialization;

    @NotNull(message = "Experience is required")
    @Positive(message = "Experience must be positive")
    private Integer experience;

    @NotNull(message = "Availability status is required")
    private Boolean isAvailable;

    @NotNull(message = "Consultation fee is required")
    @Positive(message = "Consultation fee must be positive")
    private Double consultationFee;
}
