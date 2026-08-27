package com.disease.estimator.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "patients")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private String patientName;

    @Column(nullable = false)
    private Integer age;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(nullable = false)
    private LocalDate dateOfBirth;

    @Column(nullable = false)
    private Double height; // in cm

    @Column(nullable = false)
    private Double weight; // in kg

    @Column(nullable = false)
    private Double bloodPressureSystolic;

    @Column(nullable = false)
    private Double bloodPressureDiastolic;

    @Column(nullable = false)
    private Double cholesterolLevel;

    @Column(nullable = false)
    private Double glucoseLevel;

    @Column(name = "smoking_status")
    @Enumerated(EnumType.STRING)
    private SmokingStatus smokingStatus;

    @Column(name = "alcohol_consumption")
    @Enumerated(EnumType.STRING)
    private AlcoholConsumption alcoholConsumption;

    @Column(nullable = false)
    private String medicalHistory;

    @Column(name = "family_history")
    private String familyHistory;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public enum Gender {
        MALE, FEMALE, OTHER
    }

    public enum SmokingStatus {
        NEVER, FORMER, CURRENT
    }

    public enum AlcoholConsumption {
        NONE, MODERATE, HEAVY
    }
}
