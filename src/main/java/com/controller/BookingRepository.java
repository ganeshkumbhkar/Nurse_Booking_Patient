package com.controller;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.controller.Booking.BookingStatus;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByPatientPatientId(Long patientId);
    List<Booking> findByNurseNurseId(Long nurseId);
    List<Booking> findByStatus(BookingStatus status);
}
