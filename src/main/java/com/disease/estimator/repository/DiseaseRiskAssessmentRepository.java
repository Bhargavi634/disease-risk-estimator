package com.disease.estimator.repository;

import com.disease.estimator.model.DiseaseRiskAssessment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DiseaseRiskAssessmentRepository extends JpaRepository<DiseaseRiskAssessment, Long> {
    List<DiseaseRiskAssessment> findByPatientId(Long patientId);
    List<DiseaseRiskAssessment> findByDiseaseType(DiseaseRiskAssessment.DiseaseType diseaseType);
}
