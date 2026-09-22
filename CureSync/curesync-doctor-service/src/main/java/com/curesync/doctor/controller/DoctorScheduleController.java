package com.curesync.doctor.controller;

import com.curesync.doctor.dto.CreateScheduleRequest;
import com.curesync.doctor.dto.DoctorScheduleDto;
import com.curesync.doctor.service.DoctorScheduleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/schedules")
@Tag(name = "Doctor Schedule Controller", description = "Endpoints for managing doctor availability and time slots")
public class DoctorScheduleController {

    @Autowired
    private DoctorScheduleService scheduleService;

    @PostMapping
    @Operation(summary = "Create a doctor schedule slot")
    public ResponseEntity<DoctorScheduleDto> createSchedule(@Valid @RequestBody CreateScheduleRequest request) {
        DoctorScheduleDto created = scheduleService.createSchedule(request);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/doctor/{doctorId}")
    @Operation(summary = "Get all schedule slots for a doctor")
    public ResponseEntity<List<DoctorScheduleDto>> getSchedulesByDoctor(@PathVariable Long doctorId) {
        return ResponseEntity.ok(scheduleService.getSchedulesByDoctor(doctorId));
    }

    @GetMapping("/doctor/{doctorId}/available")
    @Operation(summary = "Get available schedule slots for a doctor on a given date")
    public ResponseEntity<List<DoctorScheduleDto>> getAvailableSchedules(
            @PathVariable Long doctorId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(scheduleService.getAvailableSchedules(doctorId, date));
    }

    @GetMapping("/check")
    @Operation(summary = "Check specific schedule slot for a doctor")
    public ResponseEntity<DoctorScheduleDto> getScheduleSlot(
            @RequestParam Long doctorId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime startTime) {
        return ResponseEntity.ok(scheduleService.getScheduleSlot(doctorId, date, startTime));
    }

    @PutMapping("/{scheduleId}/availability")
    @Operation(summary = "Update availability status of a schedule slot")
    public ResponseEntity<DoctorScheduleDto> updateAvailability(
            @PathVariable Long scheduleId,
            @RequestParam boolean available) {
        return ResponseEntity.ok(scheduleService.updateAvailability(scheduleId, available));
    }

    @PostMapping("/reserve")
    @Operation(summary = "Reserve slot (Internal inter-service endpoint)")
    public ResponseEntity<Void> reserveSlot(
            @RequestParam Long doctorId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime startTime) {
        scheduleService.reserveSlot(doctorId, date, startTime);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/release")
    @Operation(summary = "Release slot (Internal inter-service endpoint)")
    public ResponseEntity<Void> releaseSlot(
            @RequestParam Long doctorId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.TIME) LocalTime startTime) {
        scheduleService.releaseSlot(doctorId, date, startTime);
        return ResponseEntity.ok().build();
    }
}
