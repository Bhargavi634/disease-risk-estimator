package com.disease.estimator.service;

import com.disease.estimator.dto.RiskAssessmentDTO;
import com.disease.estimator.model.DiseaseRiskAssessment;
import com.disease.estimator.model.Patient;
import com.disease.estimator.repository.DiseaseRiskAssessmentRepository;
import com.disease.estimator.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DiseaseRiskService {
    private final DiseaseRiskAssessmentRepository assessmentRepository;
    private final PatientRepository patientRepository;
    private final RiskCalculationEngine riskCalculationEngine;

    public RiskAssessmentDTO calculateDiseaseRisk(Long patientId, DiseaseRiskAssessment.DiseaseType diseaseType) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        // Calculate risk using ML algorithm
        Double riskScore = riskCalculationEngine.calculateRisk(patient, diseaseType);
        DiseaseRiskAssessment.RiskLevel riskLevel = determineRiskLevel(riskScore);
        String riskFactors = riskCalculationEngine.identifyRiskFactors(patient, diseaseType);
        String recommendations = riskCalculationEngine.generateRecommendations(patient, diseaseType, riskLevel);

        DiseaseRiskAssessment assessment = DiseaseRiskAssessment.builder()
                .patient(patient)
                .diseaseType(diseaseType)
                .riskScore(riskScore)
                .riskLevel(riskLevel)
                .riskFactors(riskFactors)
                .recommendations(recommendations)
                .build();

        DiseaseRiskAssessment savedAssessment = assessmentRepository.save(assessment);
        return convertToDTO(savedAssessment);
    }

    public List<RiskAssessmentDTO> getAssessmentsByPatient(Long patientId) {
        List<DiseaseRiskAssessment> assessments = assessmentRepository.findByPatientId(patientId);
        return assessments.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public List<RiskAssessmentDTO> getAssessmentsByDiseaseType(DiseaseRiskAssessment.DiseaseType diseaseType) {
        List<DiseaseRiskAssessment> assessments = assessmentRepository.findByDiseaseType(diseaseType);
        return assessments.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public RiskAssessmentDTO getAssessment(Long assessmentId) {
        DiseaseRiskAssessment assessment = assessmentRepository.findById(assessmentId)
                .orElseThrow(() -> new RuntimeException("Assessment not found"));
        return convertToDTO(assessment);
    }

    private DiseaseRiskAssessment.RiskLevel determineRiskLevel(Double riskScore) {
        if (riskScore < 25) return DiseaseRiskAssessment.RiskLevel.LOW;
        else if (riskScore < 50) return DiseaseRiskAssessment.RiskLevel.MEDIUM;
        else if (riskScore < 75) return DiseaseRiskAssessment.RiskLevel.HIGH;
        else return DiseaseRiskAssessment.RiskLevel.CRITICAL;
    }

    private RiskAssessmentDTO convertToDTO(DiseaseRiskAssessment assessment) {
        return RiskAssessmentDTO.builder()
                .id(assessment.getId())
                .patientId(assessment.getPatient().getId())
                .patientName(assessment.getPatient().getPatientName())
                .diseaseType(assessment.getDiseaseType().name())
                .riskScore(assessment.getRiskScore())
                .riskLevel(assessment.getRiskLevel().name())
                .riskFactors(assessment.getRiskFactors())
                .recommendations(assessment.getRecommendations())
                .assessmentDate(assessment.getAssessmentDate())
                .notes(assessment.getNotes())
                .build();
    }
}
