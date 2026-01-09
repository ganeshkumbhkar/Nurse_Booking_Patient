package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {
    @Autowired
    private BookingRepository bookingRepository;
    
    private NurseService nurseService;
    private PatientService patientService;
    
    // Create booking
    public Booking createBooking(Booking booking) {
        // Get nurse and patient
        Nurse nurse = nurseService.getNurseById(booking.getNurse().getNurseId());
        Patient patient = patientService.getPatientById(booking.getPatient().getPatientId());
        
        // Check if nurse is active
        if (!nurse.getActiveStatus()) {
            throw new RuntimeException("Cannot book with inactive nurse");
        }
        
        // Set the actual objects
        booking.setNurse(nurse);
        booking.setPatient(patient);
        booking.setStatus(Booking.BookingStatus.PENDING);
        booking.setCreatedAt(LocalDateTime.now());
        
        // If booking date is not set, set it to tomorrow
        if (booking.getBookingDateTime() == null) {
            booking.setBookingDateTime(LocalDateTime.now().plusDays(1));
        }
        
        return bookingRepository.save(booking);
    }
    
    // Get all bookings
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    // Get booking by ID
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with id: " + id));
    }
    
    // Get bookings by patient ID
    public List<Booking> getBookingsByPatientId(Long patientId) {
        return bookingRepository.findByPatientPatientId(patientId);
    }
    
    // Get bookings by nurse ID
    public List<Booking> getBookingsByNurseId(Long nurseId) {
        return bookingRepository.findByNurseNurseId(nurseId);
    }
    
    // Get pending bookings
    public List<Booking> getPendingBookings() {
        return bookingRepository.findByStatus(Booking.BookingStatus.PENDING);
    }
    
    // Update booking status
    public Booking updateBookingStatus(Long bookingId, String status) {
        Booking booking = getBookingById(bookingId);
        
        // Convert string to enum
        try {
            Booking.BookingStatus newStatus = Booking.BookingStatus.valueOf(status.toUpperCase());
            booking.setStatus(newStatus);
            return bookingRepository.save(booking);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid status: " + status);
        }
    }
    
    // Delete booking
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}
