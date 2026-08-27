package com.disease.estimator.service;

import com.disease.estimator.model.DiseaseRiskAssessment;
import com.disease.estimator.model.Patient;
import org.apache.commons.math3.stat.regression.SimpleRegression;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RiskCalculationEngine {

    public Double calculateRisk(Patient patient, DiseaseRiskAssessment.DiseaseType diseaseType) {
        switch (diseaseType) {
            case HEART_DISEASE:
                return calculateHeartDiseaseRisk(patient);
            case DIABETES:
                return calculateDiabetesRisk(patient);
            case STROKE:
                return calculateStrokeRisk(patient);
            case HYPERTENSION:
                return calculateHypertensionRisk(patient);
            case CANCER:
                return calculateCancerRisk(patient);
            case COPD:
                return calculateCOPDRisk(patient);
            case ALZHEIMERS:
                return calculateAlzheimersRisk(patient);
            case KIDNEY_DISEASE:
                return calculateKidneyDiseaseRisk(patient);
            default:
                return 0.0;
        }
    }

    private Double calculateHeartDiseaseRisk(Patient patient) {
        double risk = 0.0;
        
        // Framingham Risk Score based calculation
        double bmi = patient.getWeight() / ((patient.getHeight() / 100) * (patient.getHeight() / 100));
        
        // Age factor
        risk += (patient.getAge() - 40) * 0.5;
        
        // BMI factor
        if (bmi > 30) risk += 15; // Obese
        else if (bmi > 25) risk += 8; // Overweight
        
        // Blood pressure factor
        double avgBP = (patient.getBloodPressureSystolic() + patient.getBloodPressureDiastolic()) / 2;
        if (avgBP > 140) risk += 20;
        else if (avgBP > 130) risk += 10;
        
        // Cholesterol factor
        if (patient.getCholesterolLevel() > 240) risk += 15;
        else if (patient.getCholesterolLevel() > 200) risk += 8;
        
        // Smoking factor
        if (patient.getSmokingStatus() == Patient.SmokingStatus.CURRENT) risk += 25;
        else if (patient.getSmokingStatus() == Patient.SmokingStatus.FORMER) risk += 10;
        
        // Glucose factor
        if (patient.getGlucoseLevel() > 126) risk += 12;
        else if (patient.getGlucoseLevel() > 100) risk += 6;
        
        // Alcohol factor
        if (patient.getAlcoholConsumption() == Patient.AlcoholConsumption.HEAVY) risk += 10;
        
        return Math.min(100, risk);
    }

    private Double calculateDiabetesRisk(Patient patient) {
        double risk = 0.0;
        double bmi = patient.getWeight() / ((patient.getHeight() / 100) * (patient.getHeight() / 100));
        
        // Age factor
        if (patient.getAge() > 45) risk += 10;
        
        // BMI factor
        if (bmi > 30) risk += 20;
        else if (bmi > 25) risk += 10;
        
        // Glucose level (most important)
        if (patient.getGlucoseLevel() > 126) risk += 30;
        else if (patient.getGlucoseLevel() > 100) risk += 15;
        
        // Blood pressure
        if (patient.getBloodPressureSystolic() > 140) risk += 8;
        
        // Cholesterol
        if (patient.getCholesterolLevel() > 240) risk += 7;
        
        // Lifestyle factors
        if (patient.getSmokingStatus() == Patient.SmokingStatus.CURRENT) risk += 8;
        if (patient.getAlcoholConsumption() == Patient.AlcoholConsumption.HEAVY) risk += 5;
        
        return Math.min(100, risk);
    }

    private Double calculateStrokeRisk(Patient patient) {
        double risk = 0.0;
        
        // Age factor
        risk += (patient.getAge() - 50) * 0.3;
        
        // Blood pressure (major factor for stroke)
        if (patient.getBloodPressureSystolic() > 160) risk += 25;
        else if (patient.getBloodPressureSystolic() > 140) risk += 15;
        else if (patient.getBloodPressureSystolic() > 130) risk += 8;
        
        // Atrial fibrillation proxy: irregular BP readings
        if (Math.abs(patient.getBloodPressureSystolic() - patient.getBloodPressureDiastolic()) > 80) risk += 10;
        
        // Smoking
        if (patient.getSmokingStatus() == Patient.SmokingStatus.CURRENT) risk += 15;
        
        // Diabetes/Glucose
        if (patient.getGlucoseLevel() > 126) risk += 12;
        
        // Cholesterol
        if (patient.getCholesterolLevel() > 240) risk += 10;
        
        return Math.min(100, risk);
    }

    private Double calculateHypertensionRisk(Patient patient) {
        double risk = 0.0;
        double systolic = patient.getBloodPressureSystolic();
        
        if (systolic >= 180) risk = 95;
        else if (systolic >= 160) risk = 85;
        else if (systolic >= 140) risk = 70;
        else if (systolic >= 130) risk = 50;
        else if (systolic >= 120) risk = 30;
        else risk = 10;
        
        // Add age factor
        if (patient.getAge() > 60) risk += 5;
        
        // Add BMI factor
        double bmi = patient.getWeight() / ((patient.getHeight() / 100) * (patient.getHeight() / 100));
        if (bmi > 30) risk += 5;
        
        return Math.min(100, risk);
    }

    private Double calculateCancerRisk(Patient patient) {
        double risk = 0.0;
        
        // Age factor (cancer risk increases with age)
        if (patient.getAge() > 60) risk += 20;
        else if (patient.getAge() > 50) risk += 12;
        else if (patient.getAge() > 40) risk += 5;
        
        // Smoking (major cancer risk)
        if (patient.getSmokingStatus() == Patient.SmokingStatus.CURRENT) risk += 30;
        else if (patient.getSmokingStatus() == Patient.SmokingStatus.FORMER) risk += 15;
        
        // Alcohol consumption
        if (patient.getAlcoholConsumption() == Patient.AlcoholConsumption.HEAVY) risk += 15;
        
        // BMI
        double bmi = patient.getWeight() / ((patient.getHeight() / 100) * (patient.getHeight() / 100));
        if (bmi > 30) risk += 10;
        
        return Math.min(100, risk);
    }

    private Double calculateCOPDRisk(Patient patient) {
        double risk = 0.0;
        
        // Smoking is primary risk factor
        if (patient.getSmokingStatus() == Patient.SmokingStatus.CURRENT) risk += 50;
        else if (patient.getSmokingStatus() == Patient.SmokingStatus.FORMER) risk += 30;
        
        // Age
        if (patient.getAge() > 60) risk += 15;
        else if (patient.getAge() > 50) risk += 10;
        
        // BMI
        double bmi = patient.getWeight() / ((patient.getHeight() / 100) * (patient.getHeight() / 100));
        if (bmi < 18.5) risk += 5; // Underweight also risk for COPD
        
        return Math.min(100, risk);
    }

    private Double calculateAlzheimersRisk(Patient patient) {
        double risk = 0.0;
        
        // Age is primary risk factor
        if (patient.getAge() > 75) risk += 30;
        else if (patient.getAge() > 65) risk += 15;
        else if (patient.getAge() > 55) risk += 5;
        
        // Cardiovascular factors
        if (patient.getBloodPressureSystolic() > 140) risk += 10;
        if (patient.getCholesterolLevel() > 240) risk += 8;
        
        // Smoking
        if (patient.getSmokingStatus() == Patient.SmokingStatus.CURRENT) risk += 10;
        
        return Math.min(100, risk);
    }

    private Double calculateKidneyDiseaseRisk(Patient patient) {
        double risk = 0.0;
        
        // Diabetes (major risk factor)
        if (patient.getGlucoseLevel() > 126) risk += 30;
        else if (patient.getGlucoseLevel() > 100) risk += 15;
        
        // Hypertension
        if (patient.getBloodPressureSystolic() > 140) risk += 25;
        else if (patient.getBloodPressureSystolic() > 130) risk += 15;
        
        // Age
        if (patient.getAge() > 60) risk += 10;
        
        // Smoking
        if (patient.getSmokingStatus() == Patient.SmokingStatus.CURRENT) risk += 10;
        
        return Math.min(100, risk);
    }

    public String identifyRiskFactors(Patient patient, DiseaseRiskAssessment.DiseaseType diseaseType) {
        List<String> factors = new ArrayList<>();
        double bmi = patient.getWeight() / ((patient.getHeight() / 100) * (patient.getHeight() / 100));
        
        if (bmi > 30) factors.add("Obesity (BMI: " + String.format("%.1f", bmi) + ")");
        if (bmi < 18.5) factors.add("Underweight (BMI: " + String.format("%.1f", bmi) + ")");
        if (patient.getBloodPressureSystolic() > 140) factors.add("High blood pressure (" + patient.getBloodPressureSystolic() + " mmHg)");
        if (patient.getCholesterolLevel() > 240) factors.add("High cholesterol (" + patient.getCholesterolLevel() + " mg/dL)");
        if (patient.getGlucoseLevel() > 126) factors.add("High glucose level (" + patient.getGlucoseLevel() + " mg/dL)");
        if (patient.getSmokingStatus() == Patient.SmokingStatus.CURRENT) factors.add("Current smoker");
        if (patient.getSmokingStatus() == Patient.SmokingStatus.FORMER) factors.add("Former smoker");
        if (patient.getAlcoholConsumption() == Patient.AlcoholConsumption.HEAVY) factors.add("Heavy alcohol consumption");
        if (patient.getAge() > 60) factors.add("Age > 60 years");
        
        return String.join(", ", factors.isEmpty() ? List.of("No significant risk factors identified") : factors);
    }

    public String generateRecommendations(Patient patient, DiseaseRiskAssessment.DiseaseType diseaseType, DiseaseRiskAssessment.RiskLevel riskLevel) {
        List<String> recommendations = new ArrayList<>();
        
        double bmi = patient.getWeight() / ((patient.getHeight() / 100) * (patient.getHeight() / 100));
        
        if (bmi > 25) recommendations.add("Maintain healthy weight through balanced diet and regular exercise");
        if (patient.getBloodPressureSystolic() > 130) recommendations.add("Monitor and manage blood pressure, reduce salt intake");
        if (patient.getCholesterolLevel() > 200) recommendations.add("Follow a heart-healthy diet, consider medication if advised");
        if (patient.getGlucoseLevel() > 100) recommendations.add("Monitor blood sugar levels, limit sugary foods and drinks");
        if (patient.getSmokingStatus() != Patient.SmokingStatus.NEVER) recommendations.add("Quit smoking immediately, seek professional help if needed");
        if (patient.getAlcoholConsumption() != Patient.AlcoholConsumption.NONE) recommendations.add("Reduce or eliminate alcohol consumption");
        
        recommendations.add("Regular physical activity: at least 150 minutes per week");
        recommendations.add("Annual health checkups and screenings");
        
        if (riskLevel == DiseaseRiskAssessment.RiskLevel.CRITICAL) {
            recommendations.add("Urgent consultation with healthcare provider recommended");
        } else if (riskLevel == DiseaseRiskAssessment.RiskLevel.HIGH) {
            recommendations.add("Schedule appointment with healthcare provider soon");
        }
        
        return String.join("\n", recommendations);
    }
}
