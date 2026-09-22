package com.curesync.appointment.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;

public class BookAppointmentRequest {

    @NotNull(message = "Patient ID is required")
    private Long patientId;

    @NotNull(message = "Doctor ID is required")
    private Long doctorId;

    @NotNull(message = "Appointment date is required")
    private LocalDate appointmentDate;

    @NotNull(message = "Appointment time is required")
    private LocalTime appointmentTime;

    private String reason;

    public BookAppointmentRequest() {
    }

    public BookAppointmentRequest(Long patientId, Long doctorId, LocalDate appointmentDate, LocalTime appointmentTime, String reason) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.reason = reason;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public LocalTime getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(LocalTime appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public static BookAppointmentRequestBuilder builder() {
        return new BookAppointmentRequestBuilder();
    }

    public static class BookAppointmentRequestBuilder {
        private Long patientId;
        private Long doctorId;
        private LocalDate appointmentDate;
        private LocalTime appointmentTime;
        private String reason;

        public BookAppointmentRequestBuilder patientId(Long patientId) {
            this.patientId = patientId;
            return this;
        }

        public BookAppointmentRequestBuilder doctorId(Long doctorId) {
            this.doctorId = doctorId;
            return this;
        }

        public BookAppointmentRequestBuilder appointmentDate(LocalDate appointmentDate) {
            this.appointmentDate = appointmentDate;
            return this;
        }

        public BookAppointmentRequestBuilder appointmentTime(LocalTime appointmentTime) {
            this.appointmentTime = appointmentTime;
            return this;
        }

        public BookAppointmentRequestBuilder reason(String reason) {
            this.reason = reason;
            return this;
        }

        public BookAppointmentRequest build() {
            return new BookAppointmentRequest(patientId, doctorId, appointmentDate, appointmentTime, reason);
        }
    }
}
