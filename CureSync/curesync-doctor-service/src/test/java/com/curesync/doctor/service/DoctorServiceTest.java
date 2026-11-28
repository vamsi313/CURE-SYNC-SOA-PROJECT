package com.curesync.doctor.service;

import com.curesync.doctor.dto.CreateDoctorRequest;
import com.curesync.doctor.dto.DoctorDto;
import com.curesync.doctor.entity.Doctor;
import com.curesync.doctor.exception.ResourceNotFoundException;
import com.curesync.doctor.repository.DoctorRepository;
import com.curesync.doctor.service.impl.DoctorServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit Tests for DoctorService (Positive & Negative Test Cases)
 */
@ExtendWith(MockitoExtension.class)
class DoctorServiceTest {

    @Mock
    private DoctorRepository doctorRepository;

    @InjectMocks
    private DoctorServiceImpl doctorService;

    private Doctor doctor;
    private CreateDoctorRequest createRequest;

    @BeforeEach
    void setUp() {
        createRequest = CreateDoctorRequest.builder()
                .name("Dr. Bob Wilson")
                .specialization("Cardiology")
                .email("drbob@curesync.com")
                .phone("9876543210")
                .facility("City Hospital")
                .consultationFee(new BigDecimal("150.00"))
                .userId(2L)
                .build();

        doctor = Doctor.builder()
                .id(1L)
                .name("Dr. Bob Wilson")
                .specialization("Cardiology")
                .email("drbob@curesync.com")
                .phone("9876543210")
                .facility("City Hospital")
                .consultationFee(new BigDecimal("150.00"))
                .userId(2L)
                .build();
    }

    // 1. POSITIVE TEST: Create doctor profile successfully
    @Test
    void createDoctor_Success_PositiveTest() {
        when(doctorRepository.existsByEmail("drbob@curesync.com")).thenReturn(false);
        when(doctorRepository.save(any(Doctor.class))).thenReturn(doctor);

        DoctorDto result = doctorService.createDoctor(createRequest);

        assertNotNull(result);
        assertEquals("Dr. Bob Wilson", result.getName());
        assertEquals("Cardiology", result.getSpecialization());
    }

    // 2. NEGATIVE TEST: Duplicate doctor email throws IllegalArgumentException
    @Test
    void createDoctor_DuplicateEmail_NegativeTest() {
        when(doctorRepository.existsByEmail("drbob@curesync.com")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> doctorService.createDoctor(createRequest));
        verify(doctorRepository, never()).save(any());
    }

    // 3. POSITIVE TEST: Fetch existing doctor by ID
    @Test
    void getDoctorById_Success_PositiveTest() {
        when(doctorRepository.findById(1L)).thenReturn(Optional.of(doctor));

        DoctorDto result = doctorService.getDoctorById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Dr. Bob Wilson", result.getName());
    }

    // 4. NEGATIVE TEST: Non-existent doctor ID throws ResourceNotFoundException
    @Test
    void getDoctorById_NotFound_NegativeTest() {
        when(doctorRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> doctorService.getDoctorById(999L));
    }
}
