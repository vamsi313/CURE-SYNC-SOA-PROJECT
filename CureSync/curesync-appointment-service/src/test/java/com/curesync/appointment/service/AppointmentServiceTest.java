package com.curesync.appointment.service;

import com.curesync.appointment.client.*;
import com.curesync.appointment.dto.*;
import com.curesync.appointment.entity.Appointment;
import com.curesync.appointment.entity.AppointmentStatus;
import com.curesync.appointment.exception.AppointmentException;
import com.curesync.appointment.repository.AppointmentRepository;
import com.curesync.appointment.service.impl.AppointmentServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

/**
 * Unit & Service-Integration Tests for AppointmentService (Positive & Negative Test Cases)
 */
@ExtendWith(MockitoExtension.class)
class AppointmentServiceTest {

    @Mock
    private AppointmentRepository appointmentRepository;

    @Mock
    private PatientClient patientClient;

    @Mock
    private DoctorClient doctorClient;

    @Mock
    private BillingClient billingClient;

    @Mock
    private NotificationClient notificationClient;

    @InjectMocks
    private AppointmentServiceImpl appointmentService;

    private BookAppointmentRequest bookRequest;
    private PatientResponse patientResponse;
    private DoctorResponse doctorResponse;
    private Appointment appointment;

    @BeforeEach
    void setUp() {
        bookRequest = BookAppointmentRequest.builder()
                .patientId(1L)
                .doctorId(2L)
                .appointmentDate(LocalDate.of(2026, 10, 1))
                .appointmentTime(LocalTime.of(10, 0))
                .reason("Routine Checkup")
                .build();

        patientResponse = PatientResponse.builder()
                .id(1L)
                .name("Alice")
                .email("alice@example.com")
                .build();

        doctorResponse = DoctorResponse.builder()
                .id(2L)
                .name("Dr. Bob")
                .consultationFee(new BigDecimal("150.00"))
                .build();

        appointment = Appointment.builder()
                .id(10L)
                .patientId(1L)
                .doctorId(2L)
                .appointmentDate(LocalDate.of(2026, 10, 1))
                .appointmentTime(LocalTime.of(10, 0))
                .status(AppointmentStatus.SCHEDULED)
                .reason("Routine Checkup")
                .build();
    }

    // 1. POSITIVE TEST: Book appointment with automatic Doctor slot reservation and Billing invoice
    @Test
    void bookAppointment_Success_PositiveTest() {
        when(patientClient.getPatientById(1L)).thenReturn(patientResponse);
        when(doctorClient.getDoctorById(2L)).thenReturn(doctorResponse);
        when(appointmentRepository.existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
                anyLong(), any(), any(), any())).thenReturn(false);
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(appointment);

        AppointmentDto result = appointmentService.bookAppointment(bookRequest);

        assertNotNull(result);
        assertEquals(10L, result.getId());
        assertEquals(AppointmentStatus.SCHEDULED, result.getStatus());
        // Verify cross-service communication
        verify(doctorClient, times(1)).reserveSlot(eq(2L), any(), any());
        verify(billingClient, times(1)).createInvoice(any());
    }

    // 2. NEGATIVE TEST: Double-booking prevention throws AppointmentException
    @Test
    void bookAppointment_DoubleBooking_NegativeTest() {
        when(doctorClient.getDoctorById(2L)).thenReturn(doctorResponse);
        when(appointmentRepository.existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
                anyLong(), any(), any(), any())).thenReturn(true);

        assertThrows(AppointmentException.class, () -> appointmentService.bookAppointment(bookRequest));
        verify(appointmentRepository, never()).save(any());
        verify(billingClient, never()).createInvoice(any());
    }

    // 3. NEGATIVE TEST: Non-existent Doctor ID throws AppointmentException
    @Test
    void bookAppointment_DoctorNotFound_NegativeTest() {
        when(doctorClient.getDoctorById(2L)).thenReturn(null);

        assertThrows(AppointmentException.class, () -> appointmentService.bookAppointment(bookRequest));
        verify(appointmentRepository, never()).save(any());
    }

    // 4. POSITIVE TEST: Cancel appointment updates status and releases Doctor slot
    @Test
    void cancelAppointment_ReleasesSlot_PositiveTest() {
        when(appointmentRepository.findById(10L)).thenReturn(Optional.of(appointment));
        Appointment cancelled = Appointment.builder()
                .id(10L).patientId(1L).doctorId(2L)
                .appointmentDate(LocalDate.of(2026, 10, 1))
                .appointmentTime(LocalTime.of(10, 0))
                .status(AppointmentStatus.CANCELLED)
                .build();
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(cancelled);

        assertDoesNotThrow(() -> appointmentService.cancelAppointment(10L));
        // Verify slot is released back to doctor schedule
        verify(doctorClient, times(1)).releaseSlot(eq(2L), any(), any());
    }
}
