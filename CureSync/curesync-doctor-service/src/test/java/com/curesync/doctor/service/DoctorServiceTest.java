package com.curesync.doctor.service;

import com.curesync.doctor.dto.CreateDoctorRequest;
import com.curesync.doctor.dto.DoctorDto;
import com.curesync.doctor.entity.Doctor;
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
                .facility("General Hospital")
                .consultationFee(new BigDecimal("150.00"))
                .userId(2L)
                .build();

        doctor = Doctor.builder()
                .id(1L)
                .name("Dr. Bob Wilson")
                .specialization("Cardiology")
                .email("drbob@curesync.com")
                .phone("9876543210")
                .facility("General Hospital")
                .consultationFee(new BigDecimal("150.00"))
                .userId(2L)
                .build();
    }

    @Test
    void createDoctor_Success() {
        when(doctorRepository.existsByEmail(anyString())).thenReturn(false);
        when(doctorRepository.save(any(Doctor.class))).thenReturn(doctor);

        DoctorDto result = doctorService.createDoctor(createRequest);

        assertNotNull(result);
        assertEquals("Dr. Bob Wilson", result.getName());
        assertEquals("Cardiology", result.getSpecialization());
        verify(doctorRepository, times(1)).save(any(Doctor.class));
    }

    @Test
    void getDoctorById_Success() {
        when(doctorRepository.findById(1L)).thenReturn(Optional.of(doctor));

        DoctorDto result = doctorService.getDoctorById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Dr. Bob Wilson", result.getName());
    }
}
