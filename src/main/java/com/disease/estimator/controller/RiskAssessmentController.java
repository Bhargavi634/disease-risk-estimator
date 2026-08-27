package com.disease.estimator.controller;

import com.disease.estimator.dto.RiskAssessmentDTO;
import com.disease.estimator.model.DiseaseRiskAssessment;
import com.disease.estimator.service.DiseaseRiskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assessments")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class RiskAssessmentController {
    private final DiseaseRiskService diseaseRiskService;

    @PostMapping("/calculate")
    public ResponseEntity<RiskAssessmentDTO> calculateRisk(
            @RequestParam Long patientId,
            @RequestParam String diseaseType) {
        RiskAssessmentDTO assessment = diseaseRiskService.calculateDiseaseRisk(
                patientId,
                DiseaseRiskAssessment.DiseaseType.valueOf(diseaseType)
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(assessment);
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<RiskAssessmentDTO>> getAssessmentsByPatient(@PathVariable Long patientId) {
        List<RiskAssessmentDTO> assessments = diseaseRiskService.getAssessmentsByPatient(patientId);
        return ResponseEntity.ok(assessments);
    }

    @GetMapping("/{assessmentId}")
    public ResponseEntity<RiskAssessmentDTO> getAssessment(@PathVariable Long assessmentId) {
        RiskAssessmentDTO assessment = diseaseRiskService.getAssessment(assessmentId);
        return ResponseEntity.ok(assessment);
    }

    @GetMapping("/disease/{diseaseType}")
    public ResponseEntity<List<RiskAssessmentDTO>> getAssessmentsByDisease(@PathVariable String diseaseType) {
        List<RiskAssessmentDTO> assessments = diseaseRiskService.getAssessmentsByDiseaseType(
                DiseaseRiskAssessment.DiseaseType.valueOf(diseaseType)
        );
        return ResponseEntity.ok(assessments);
    }
}
