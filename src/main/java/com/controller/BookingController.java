package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    
    @Autowired
    private BookingService bookingService;
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createBooking(@RequestBody Booking booking) {
        try {
            Booking savedBooking = bookingService.createBooking(booking);
            return createSuccessResponse("Booking created successfully", savedBooking);
        } catch (Exception e) {
            return createErrorResponse(e.getMessage());
        }
    }
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllBookings() {
        try {
            List<Booking> bookings = bookingService.getAllBookings();
            return createSuccessResponse("Bookings retrieved successfully", bookings);
        } catch (Exception e) {
            return createErrorResponse(e.getMessage());
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getBookingById(@PathVariable Long id) {
        try {
            Booking booking = bookingService.getBookingById(id);
            return createSuccessResponse("Booking retrieved successfully", booking);
        } catch (Exception e) {
            return createErrorResponse(e.getMessage());
        }
    }
    
    @GetMapping("/patient/{patientId}")
    public ResponseEntity<Map<String, Object>> getBookingsByPatient(@PathVariable Long patientId) {
        try {
            List<Booking> bookings = bookingService.getBookingsByPatientId(patientId);
            return createSuccessResponse("Patient bookings retrieved", bookings);
        } catch (Exception e) {
            return createErrorResponse(e.getMessage());
        }
    }
    
    @GetMapping("/nurse/{nurseId}")
    public ResponseEntity<Map<String, Object>> getBookingsByNurse(@PathVariable Long nurseId) {
        try {
            List<Booking> bookings = bookingService.getBookingsByNurseId(nurseId);
            return createSuccessResponse("Nurse bookings retrieved", bookings);
        } catch (Exception e) {
            return createErrorResponse(e.getMessage());
        }
    }
    
    @GetMapping("/pending")
    public ResponseEntity<Map<String, Object>> getPendingBookings() {
        try {
            List<Booking> bookings = bookingService.getPendingBookings();
            return createSuccessResponse("Pending bookings retrieved", bookings);
        } catch (Exception e) {
            return createErrorResponse(e.getMessage());
        }
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<Map<String, Object>> updateBookingStatus(
            @PathVariable Long id, 
            @RequestParam String status) {
        try {
            Booking booking = bookingService.updateBookingStatus(id, status);
            return createSuccessResponse("Booking status updated", booking);
        } catch (Exception e) {
            return createErrorResponse(e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteBooking(@PathVariable Long id) {
        try {
            bookingService.deleteBooking(id);
            return createSuccessResponse("Booking deleted successfully", null);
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