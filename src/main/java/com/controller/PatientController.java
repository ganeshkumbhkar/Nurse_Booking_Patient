package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    
    @Autowired
    private PatientService patientService;
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> registerPatient(@RequestBody Patient patient) {
        try {
            Patient savedPatient = patientService.registerPatient(patient);
            return createSuccessResponse("Patient registered successfully", savedPatient);
        } catch (Exception e) {
            return createErrorResponse(e.getMessage());
        }
    }
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllPatients() {
        try {
            List<Patient> patients = patientService.getAllPatients();
            return createSuccessResponse("Patients retrieved successfully", patients);
        } catch (Exception e) {
            return createErrorResponse(e.getMessage());
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getPatientById(@PathVariable Long id) {
        try {
            Patient patient = patientService.getPatientById(id);
            return createSuccessResponse("Patient retrieved successfully", patient);
        } catch (Exception e) {
            return createErrorResponse(e.getMessage());
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updatePatient(@PathVariable Long id, @RequestBody Patient patient) {
        try {
            Patient updatedPatient = patientService.updatePatient(id, patient);
            return createSuccessResponse("Patient updated successfully", updatedPatient);
        } catch (Exception e) {
            return createErrorResponse(e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deletePatient(@PathVariable Long id) {
        try {
            patientService.deletePatient(id);
            return createSuccessResponse("Patient deleted successfully", null);
        } catch (Exception e) {
            return createErrorResponse(e.getMessage());
        }
    }
    
    // Helper methods
    private ResponseEntity<Map<String, Object>> createSuccessResponse(String message, Object data) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", message);
        response.put("data", data);
        return ResponseEntity.ok(response);
    }
    
    private ResponseEntity<Map<String, Object>> createErrorResponse(String errorMessage) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", errorMessage);
        response.put("data", null);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}