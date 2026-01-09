package com.controller;
//6. Controller Layer (Simplified - Direct Entity usage)

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class NurseController {
 
 @Autowired
 private NurseService nurseService;
 
 // POST - Register new nurse
 @PostMapping("/nurses")
 public ResponseEntity<Map<String, Object>> registerNurse(@RequestBody Nurse nurse) {
     try {
         Nurse savedNurse = nurseService.registerNurse(nurse);
         return createSuccessResponse("Nurse registered successfully", savedNurse);
     } catch (Exception e) {
         return createErrorResponse(e.getMessage());
     }
 }
 
 // GET - Get all nurses
 @GetMapping("/nurses")
 public ResponseEntity<Map<String, Object>> getAllNurses() {
     try {
         List<Nurse> nurses = nurseService.getAllNurses();
         return createSuccessResponse("Nurses retrieved successfully", nurses);
     } catch (Exception e) {
         return createErrorResponse(e.getMessage());
     }
 }
 
 // GET - Get nurse by ID
 @GetMapping("/nurses/{id}")
 public ResponseEntity<Map<String, Object>> getNurseById(@PathVariable Long id) {
     try {
         Nurse nurse = nurseService.getNurseById(id);
         return createSuccessResponse("Nurse retrieved successfully", nurse);
     } catch (Exception e) {
         return createErrorResponse(e.getMessage());
     }
 }
 
 // PUT - Update nurse
 @PutMapping("/nurses/{id}")
 public ResponseEntity<Map<String, Object>> updateNurse(@PathVariable Long id, @RequestBody Nurse nurse) {
     try {
         Nurse updatedNurse = nurseService.updateNurse(id, nurse);
         return createSuccessResponse("Nurse updated successfully", updatedNurse);
     } catch (Exception e) {
         return createErrorResponse(e.getMessage());
     }
 }
 
 // DELETE - Delete nurse
 @DeleteMapping("/nurses/{id}")
 public ResponseEntity<Map<String, Object>> deleteNurse(@PathVariable Long id) {
     try {
         nurseService.deleteNurse(id);
         return createSuccessResponse("Nurse deleted successfully", null);
     } catch (Exception e) {
         return createErrorResponse(e.getMessage());
     }
 }
 
 // Helper methods for response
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