package com.curesync.doctor.controller;

import com.curesync.doctor.dto.CreateDoctorRequest;
import com.curesync.doctor.dto.DoctorDto;
import com.curesync.doctor.dto.DoctorWithSlotsDto;
import com.curesync.doctor.service.DoctorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@Tag(name = "Doctor Controller", description = "Endpoints for managing doctor profiles, specializations, and available slots")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @PostMapping
    @Operation(summary = "Create doctor profile")
    public ResponseEntity<DoctorDto> createDoctor(@Valid @RequestBody CreateDoctorRequest request) {
        DoctorDto created = doctorService.createDoctor(request);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get all doctors")
    public ResponseEntity<List<DoctorDto>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get doctor by ID")
    public ResponseEntity<DoctorDto> getDoctorById(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Get doctor by email")
    public ResponseEntity<DoctorDto> getDoctorByEmail(@PathVariable String email) {
        return ResponseEntity.ok(doctorService.getDoctorByEmail(email));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get doctor by user ID")
    public ResponseEntity<DoctorDto> getDoctorByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(doctorService.getDoctorByUserId(userId));
    }

    @GetMapping("/search")
    @Operation(summary = "Search doctors by specialization")
    public ResponseEntity<List<DoctorDto>> searchBySpecialization(@RequestParam String specialization) {
        return ResponseEntity.ok(doctorService.searchBySpecialization(specialization));
    }

    @GetMapping("/specialization-with-slots")
    @Operation(summary = "Display doctors matching specialization along with consultation fees and available schedule slots")
    public ResponseEntity<List<DoctorWithSlotsDto>> getDoctorsWithAvailableSlots(
            @RequestParam(defaultValue = "General Physician") String specialization) {
        return ResponseEntity.ok(doctorService.getDoctorsWithAvailableSlotsBySpecialization(specialization));
    }

    @GetMapping("/general-physicians")
    @Operation(summary = "Displays doctors matching General Physician specialization along with their available slots and consultation fees")
    public ResponseEntity<List<DoctorWithSlotsDto>> getGeneralPhysicians() {
        return ResponseEntity.ok(doctorService.getGeneralPhysiciansWithSlots());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update doctor profile")
    public ResponseEntity<DoctorDto> updateDoctor(@PathVariable Long id, @Valid @RequestBody CreateDoctorRequest request) {
        return ResponseEntity.ok(doctorService.updateDoctor(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete doctor profile")
    public ResponseEntity<Void> deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }
}
