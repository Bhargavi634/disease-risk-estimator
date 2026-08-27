package com.disease.estimator.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RiskAssessmentDTO {
    private Long id;
    private Long patientId;
    private String patientName;
    private String diseaseType;
    private Double riskScore;
    private String riskLevel;
    private String riskFactors;
    private String recommendations;
    private LocalDateTime assessmentDate;
    private String notes;
}
