package com.controller;
//7. Simple Global Exception Handler


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
 
 @ExceptionHandler(Exception.class)
 public ResponseEntity<Map<String, Object>> handleException(Exception e) {
     Map<String, Object> response = new HashMap<>();
     response.put("success", false);
     response.put("message", "Error: " + e.getMessage());
     response.put("data", null);
     
     return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
 }
 
 @ExceptionHandler(RuntimeException.class)
 public ResponseEntity<Map<String, Object>> handleRuntimeException(RuntimeException e) {
     Map<String, Object> response = new HashMap<>();
     response.put("success", false);
     response.put("message", e.getMessage());
     response.put("data", null);
     
     return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
 }
}