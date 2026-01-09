package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    
    @Autowired
    private PatientRepository patientRepository;
    
    // Register patient
    public Patient registerPatient(Patient patient) {
        // Basic validation
        if (patient.getPatientName() == null || patient.getPatientName().isEmpty()) {
            throw new RuntimeException("Patient name is required");
        }
        
        if (patient.getEmergencyContactNumber() == null || patient.getEmergencyContactNumber().isEmpty()) {
            throw new RuntimeException("Emergency contact number is required");
        }
        
        return patientRepository.save(patient);
    }
    
    // Get all patients
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }
    
    // Get patient by ID
    public Patient getPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));
    }
    
    // Update patient
    public Patient updatePatient(Long id, Patient updatedPatient) {
        Patient existingPatient = getPatientById(id);
        
        if (updatedPatient.getPatientName() != null) {
            existingPatient.setPatientName(updatedPatient.getPatientName());
        }
        if (updatedPatient.getGender() != null) {
            existingPatient.setGender(updatedPatient.getGender());
        }
        if (updatedPatient.getDob() != null) {
            existingPatient.setDob(updatedPatient.getDob());
        }
        if (updatedPatient.getAge() != null) {
            existingPatient.setAge(updatedPatient.getAge());
        }
        if (updatedPatient.getEmergencyContactNumber() != null) {
            existingPatient.setEmergencyContactNumber(updatedPatient.getEmergencyContactNumber());
        }
        if (updatedPatient.getPreferredShift() != null) {
            existingPatient.setPreferredShift(updatedPatient.getPreferredShift());
        }
        
        return patientRepository.save(existingPatient);
    }
    
    // Delete patient
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }
}