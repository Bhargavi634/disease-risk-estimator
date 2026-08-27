package com.disease.estimator.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientDTO {
    private Long id;

    @NotNull(message = "Patient name is required")
    private String patientName;

    @NotNull(message = "Age is required")
    @Min(1)
    @Max(150)
    private Integer age;

    @NotNull(message = "Gender is required")
    private String gender; // MALE, FEMALE, OTHER

    @NotNull(message = "Date of birth is required")
    private LocalDate dateOfBirth;

    @NotNull(message = "Height is required")
    @Min(50)
    @Max(250)
    private Double height;

    @NotNull(message = "Weight is required")
    @Min(20)
    @Max(500)
    private Double weight;

    @NotNull(message = "Systolic blood pressure is required")
    private Double bloodPressureSystolic;

    @NotNull(message = "Diastolic blood pressure is required")
    private Double bloodPressureDiastolic;

    @NotNull(message = "Cholesterol level is required")
    private Double cholesterolLevel;

    @NotNull(message = "Glucose level is required")
    private Double glucoseLevel;

    @NotNull(message = "Smoking status is required")
    private String smokingStatus; // NEVER, FORMER, CURRENT

    @NotNull(message = "Alcohol consumption is required")
    private String alcoholConsumption; // NONE, MODERATE, HEAVY

    @NotNull(message = "Medical history is required")
    private String medicalHistory;

    private String familyHistory;
}
