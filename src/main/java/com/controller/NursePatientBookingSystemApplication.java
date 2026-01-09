package com.controller;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
    "com.controller",
    "com.service", 
    "com.model",
    "com.repository",
    "com.main"
})
public class NursePatientBookingSystemApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(NursePatientBookingSystemApplication.class, args);
        System.out.println("✅ ==================================");
        System.out.println("✅ Application started successfully!");
        System.out.println("✅ Server: http://localhost:8080");
        System.out.println("✅ ==================================");
        System.out.println("✅ Nurse APIs:");
        System.out.println("✅ POST Nurse: http://localhost:8080/api/nurses");
        System.out.println("✅ GET Nurses: http://localhost:8080/api/nurses");
        System.out.println("✅ ==================================");
    }
}