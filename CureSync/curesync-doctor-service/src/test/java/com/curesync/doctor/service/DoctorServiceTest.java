package com.curesync.doctor.service;

import com.curesync.doctor.dto.CreateDoctorRequest;
import com.curesync.doctor.dto.DoctorDto;
import com.curesync.doctor.dto.DoctorWithSlotsDto;
import com.curesync.doctor.entity.Doctor;
import com.curesync.doctor.entity.DoctorSchedule;
import com.curesync.doctor.exception.ResourceNotFoundException;
import com.curesync.doctor.repository.DoctorRepository;
import com.curesync.doctor.repository.DoctorScheduleRepository;
import com.curesync.doctor.service.impl.DoctorServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit Tests for DoctorService (Positive & Negative Test Cases + AssertJ)
 */
@ExtendWith(MockitoExtension.class)
class DoctorServiceTest {

    @Mock
    private DoctorRepository doctorRepository;

    @Mock
    private DoctorScheduleRepository doctorScheduleRepository;

    @InjectMocks
    private DoctorServiceImpl doctorService;

    private Doctor doctor;
    private Doctor generalPhysician;
    private DoctorSchedule availableSlot;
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

        generalPhysician = Doctor.builder()
                .id(7L)
                .name("Dr. Venkateswara Rao")
                .specialization("General Physician")
                .email("venkat.physician@cityhospital.com")
                .phone("9876543277")
                .facility("City Hospital")
                .consultationFee(new BigDecimal("400.00"))
                .userId(7L)
                .build();

        availableSlot = new DoctorSchedule(101L, 7L, LocalDate.of(2026, 12, 1),
                LocalTime.of(9, 0), LocalTime.of(9, 30), true);
    }

    // 1. POSITIVE TEST: Create doctor profile successfully
    @Test
    void createDoctor_Success_PositiveTest() {
        when(doctorRepository.existsByEmail("drbob@curesync.com")).thenReturn(false);
        when(doctorRepository.save(any(Doctor.class))).thenReturn(doctor);

        DoctorDto result = doctorService.createDoctor(createRequest);

        assertNotNull(result);
        assertThat(result.getName()).isEqualTo("Dr. Bob Wilson");
        assertThat(result.getSpecialization()).isEqualTo("Cardiology");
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

    // 5. POSITIVE TEST (Review Task): Display Doctor matching General Physician with slots & fees
    @Test
    void getDoctorsWithAvailableSlots_GeneralPhysician_PositiveTest() {
        when(doctorRepository.findBySpecializationContainingIgnoreCase("General Physician"))
                .thenReturn(Collections.singletonList(generalPhysician));
        when(doctorScheduleRepository.findByDoctorIdAndAvailableTrue(7L))
                .thenReturn(Collections.singletonList(availableSlot));

        List<DoctorWithSlotsDto> result = doctorService.getGeneralPhysiciansWithSlots();

        assertThat(result).isNotNull().hasSize(1);
        DoctorWithSlotsDto doc = result.get(0);
        assertThat(doc.getName()).isEqualTo("Dr. Venkateswara Rao");
        assertThat(doc.getSpecialization()).isEqualTo("General Physician");
        assertThat(doc.getConsultationFee()).isEqualByComparingTo("400.00");
        assertThat(doc.getAvailableSlots()).hasSize(1);
        assertThat(doc.getAvailableSlots().get(0).getStartTime()).isEqualTo(LocalTime.of(9, 0));
    }

    // 6. NEGATIVE TEST: No doctors matching specialization returns empty list
    @Test
    void getDoctorsWithAvailableSlots_NoMatch_NegativeTest() {
        when(doctorRepository.findBySpecializationContainingIgnoreCase("UnknownSpecialization"))
                .thenReturn(Collections.emptyList());

        List<DoctorWithSlotsDto> result = doctorService.getDoctorsWithAvailableSlotsBySpecialization("UnknownSpecialization");

        assertThat(result).isNotNull().isEmpty();
    }
}
