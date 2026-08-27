package com.disease.estimator.service;

import com.disease.estimator.dto.PatientDTO;
import com.disease.estimator.model.Patient;
import com.disease.estimator.model.User;
import com.disease.estimator.repository.PatientRepository;
import com.disease.estimator.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

    public PatientDTO createPatient(PatientDTO patientDTO, Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Patient patient = Patient.builder()
                .user(user)
                .patientName(patientDTO.getPatientName())
                .age(patientDTO.getAge())
                .gender(Patient.Gender.valueOf(patientDTO.getGender()))
                .dateOfBirth(patientDTO.getDateOfBirth())
                .height(patientDTO.getHeight())
                .weight(patientDTO.getWeight())
                .bloodPressureSystolic(patientDTO.getBloodPressureSystolic())
                .bloodPressureDiastolic(patientDTO.getBloodPressureDiastolic())
                .cholesterolLevel(patientDTO.getCholesterolLevel())
                .glucoseLevel(patientDTO.getGlucoseLevel())
                .smokingStatus(Patient.SmokingStatus.valueOf(patientDTO.getSmokingStatus()))
                .alcoholConsumption(Patient.AlcoholConsumption.valueOf(patientDTO.getAlcoholConsumption()))
                .medicalHistory(patientDTO.getMedicalHistory())
                .familyHistory(patientDTO.getFamilyHistory())
                .build();

        Patient savedPatient = patientRepository.save(patient);
        return convertToDTO(savedPatient);
    }

    public PatientDTO updatePatient(Long patientId, PatientDTO patientDTO) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        patient.setPatientName(patientDTO.getPatientName());
        patient.setAge(patientDTO.getAge());
        patient.setHeight(patientDTO.getHeight());
        patient.setWeight(patientDTO.getWeight());
        patient.setBloodPressureSystolic(patientDTO.getBloodPressureSystolic());
        patient.setBloodPressureDiastolic(patientDTO.getBloodPressureDiastolic());
        patient.setCholesterolLevel(patientDTO.getCholesterolLevel());
        patient.setGlucoseLevel(patientDTO.getGlucoseLevel());
        patient.setSmokingStatus(Patient.SmokingStatus.valueOf(patientDTO.getSmokingStatus()));
        patient.setAlcoholConsumption(Patient.AlcoholConsumption.valueOf(patientDTO.getAlcoholConsumption()));
        patient.setMedicalHistory(patientDTO.getMedicalHistory());
        patient.setFamilyHistory(patientDTO.getFamilyHistory());

        Patient updatedPatient = patientRepository.save(patient);
        return convertToDTO(updatedPatient);
    }

    public PatientDTO getPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        return convertToDTO(patient);
    }

    public List<PatientDTO> getPatientsByUser(Long userId) {
        List<Patient> patients = patientRepository.findByUserId(userId);
        return patients.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    public void deletePatient(Long patientId) {
        patientRepository.deleteById(patientId);
    }

    private PatientDTO convertToDTO(Patient patient) {
        return PatientDTO.builder()
                .id(patient.getId())
                .patientName(patient.getPatientName())
                .age(patient.getAge())
                .gender(patient.getGender().name())
                .dateOfBirth(patient.getDateOfBirth())
                .height(patient.getHeight())
                .weight(patient.getWeight())
                .bloodPressureSystolic(patient.getBloodPressureSystolic())
                .bloodPressureDiastolic(patient.getBloodPressureDiastolic())
                .cholesterolLevel(patient.getCholesterolLevel())
                .glucoseLevel(patient.getGlucoseLevel())
                .smokingStatus(patient.getSmokingStatus().name())
                .alcoholConsumption(patient.getAlcoholConsumption().name())
                .medicalHistory(patient.getMedicalHistory())
                .familyHistory(patient.getFamilyHistory())
                .build();
    }
}
