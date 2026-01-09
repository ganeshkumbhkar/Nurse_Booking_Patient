package com.controller;
//5. Service Layer (Simplified - No DTOs)

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NurseService {
 
 @Autowired
 private NurseRepository nurseRepository;
 
 // Register a new nurse
 public Nurse registerNurse(Nurse nurse) {
     // Basic validation
     if (nurse.getEmailAddress() == null || nurse.getEmailAddress().isEmpty()) {
         throw new RuntimeException("Email is required");
     }
     
     if (nurse.getMobileNumber() == null || nurse.getMobileNumber().isEmpty()) {
         throw new RuntimeException("Mobile number is required");
     }
     
     // Check if email already exists
     if (nurseRepository.existsByEmailAddress(nurse.getEmailAddress())) {
         throw new RuntimeException("Email already registered");
     }
     
     // Check if mobile already exists
     if (nurseRepository.existsByMobileNumber(nurse.getMobileNumber())) {
         throw new RuntimeException("Mobile number already registered");
     }
     
     // Set default values
     nurse.setActiveStatus(true);
     
     // Save to database
     return nurseRepository.save(nurse);
 }
 
 // Get all nurses
 public List<Nurse> getAllNurses() {
     return nurseRepository.findByActiveStatusTrue();
 }
 
 // Get nurse by ID
 public Nurse getNurseById(Long id) {
     return nurseRepository.findById(id)
             .orElseThrow(() -> new RuntimeException("Nurse not found with id: " + id));
 }
 
 // Update nurse
 public Nurse updateNurse(Long id, Nurse updatedNurse) {
     Nurse existingNurse = getNurseById(id);
     
     // Update only allowed fields
     if (updatedNurse.getFullName() != null) {
         existingNurse.setFullName(updatedNurse.getFullName());
     }
     if (updatedNurse.getMobileNumber() != null) {
         existingNurse.setMobileNumber(updatedNurse.getMobileNumber());
     }
     if (updatedNurse.getEmailAddress() != null) {
         existingNurse.setEmailAddress(updatedNurse.getEmailAddress());
     }
     if (updatedNurse.getYearsOfExperience() != null) {
         existingNurse.setYearsOfExperience(updatedNurse.getYearsOfExperience());
     }
     if (updatedNurse.getSpecializedSkills() != null) {
         existingNurse.setSpecializedSkills(updatedNurse.getSpecializedSkills());
     }
     if (updatedNurse.getActiveStatus() != null) {
         existingNurse.setActiveStatus(updatedNurse.getActiveStatus());
     }
     
     return nurseRepository.save(existingNurse);
 }
 
 // Delete nurse (soft delete)
 public void deleteNurse(Long id) {
     Nurse nurse = getNurseById(id);
     nurse.setActiveStatus(false);
     nurseRepository.save(nurse);
 }
}
