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

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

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
                .reason("Checkup")
                .build();

        patientResponse = PatientResponse.builder()
                .id(1L)
                .name("Alice Smith")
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
                .reason("Checkup")
                .build();
    }

    @Test
    void bookAppointment_Success() {
        when(patientClient.getPatientById(1L)).thenReturn(patientResponse);
        when(doctorClient.getDoctorById(2L)).thenReturn(doctorResponse);
        when(appointmentRepository.existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
                anyLong(), any(), any(), any())).thenReturn(false);
        when(appointmentRepository.save(any(Appointment.class))).thenReturn(appointment);

        AppointmentDto result = appointmentService.bookAppointment(bookRequest);

        assertNotNull(result);
        assertEquals(10L, result.getId());
        assertEquals(AppointmentStatus.SCHEDULED, result.getStatus());
        verify(doctorClient, times(1)).reserveSlot(eq(2L), any(), any());
        verify(billingClient, times(1)).createInvoice(any());
    }

    @Test
    void bookAppointment_DoubleBooking_ThrowsException() {
        when(doctorClient.getDoctorById(2L)).thenReturn(doctorResponse);
        when(appointmentRepository.existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
                anyLong(), any(), any(), any())).thenReturn(true);

        assertThrows(AppointmentException.class, () -> appointmentService.bookAppointment(bookRequest));
        verify(appointmentRepository, never()).save(any());
    }
}
