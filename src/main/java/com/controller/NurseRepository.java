package com.controller;
//4. Repository Interfaces (simplified)



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NurseRepository extends JpaRepository<Nurse, Long> {
 // Find active nurses
 List<Nurse> findByActiveStatusTrue();
 
 // Check if email exists
 boolean existsByEmailAddress(String email);
 
 // Check if mobile exists
 boolean existsByMobileNumber(String mobile);
}