package com.disease.estimator.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.Map;

@Entity
@Table(name = "disease_risk_assessments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DiseaseRiskAssessment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private DiseaseType diseaseType;

    @Column(nullable = false)
    private Double riskScore; // 0-100

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private RiskLevel riskLevel; // LOW, MEDIUM, HIGH, CRITICAL

    @Column(columnDefinition = "LONGTEXT")
    private String riskFactors;

    @Column(columnDefinition = "LONGTEXT")
    private String recommendations;

    @Column(name = "assessment_date")
    private LocalDateTime assessmentDate;

    @Column(name = "notes")
    private String notes;

    @PrePersist
    protected void onCreate() {
        assessmentDate = LocalDateTime.now();
    }

    public enum DiseaseType {
        HEART_DISEASE,
        DIABETES,
        STROKE,
        HYPERTENSION,
        CANCER,
        COPD,
        ALZHEIMERS,
        KIDNEY_DISEASE
    }

    public enum RiskLevel {
        LOW, MEDIUM, HIGH, CRITICAL
    }
}
