package com.disease.estimator.controller;

import com.disease.estimator.dto.PatientDTO;
import com.disease.estimator.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class PatientController {
    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<PatientDTO> createPatient(
            @Valid @RequestBody PatientDTO patientDTO,
            Authentication authentication) {
        Long userId = extractUserIdFromAuth(authentication);
        PatientDTO createdPatient = patientService.createPatient(patientDTO, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdPatient);
    }

    @GetMapping("/{patientId}")
    public ResponseEntity<PatientDTO> getPatient(@PathVariable Long patientId) {
        PatientDTO patient = patientService.getPatient(patientId);
        return ResponseEntity.ok(patient);
    }

    @GetMapping
    public ResponseEntity<List<PatientDTO>> getPatients(Authentication authentication) {
        Long userId = extractUserIdFromAuth(authentication);
        List<PatientDTO> patients = patientService.getPatientsByUser(userId);
        return ResponseEntity.ok(patients);
    }

    @PutMapping("/{patientId}")
    public ResponseEntity<PatientDTO> updatePatient(
            @PathVariable Long patientId,
            @Valid @RequestBody PatientDTO patientDTO) {
        PatientDTO updatedPatient = patientService.updatePatient(patientId, patientDTO);
        return ResponseEntity.ok(updatedPatient);
    }

    @DeleteMapping("/{patientId}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long patientId) {
        patientService.deletePatient(patientId);
        return ResponseEntity.noContent().build();
    }

    private Long extractUserIdFromAuth(Authentication authentication) {
        // Implementation depends on how you set up security
        // For now, return a placeholder
        return 1L; // Replace with actual extraction logic
    }
}
