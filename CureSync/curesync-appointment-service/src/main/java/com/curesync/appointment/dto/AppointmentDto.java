package com.curesync.appointment.dto;

import com.curesync.appointment.entity.AppointmentStatus;
import java.time.LocalDate;
import java.time.LocalTime;

public class AppointmentDto {
    private Long id;
    private Long patientId;
    private Long doctorId;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private AppointmentStatus status;
    private String reason;
    private PatientResponse patient;
    private DoctorResponse doctor;

    public AppointmentDto() {
    }

    public AppointmentDto(Long id, Long patientId, Long doctorId, LocalDate appointmentDate, LocalTime appointmentTime, AppointmentStatus status, String reason, PatientResponse patient, DoctorResponse doctor) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.status = status;
        this.reason = reason;
        this.patient = patient;
        this.doctor = doctor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public PatientResponse getPatient() {
        return patient;
    }

    public void setPatient(PatientResponse patient) {
        this.patient = patient;
    }

    public DoctorResponse getDoctor() {
        return doctor;
    }

    public void setDoctor(DoctorResponse doctor) {
        this.doctor = doctor;
    }

    public static AppointmentDtoBuilder builder() {
        return new AppointmentDtoBuilder();
    }

    public static class AppointmentDtoBuilder {
        private Long id;
        private Long patientId;
        private Long doctorId;
        private LocalDate appointmentDate;
        private LocalTime appointmentTime;
        private AppointmentStatus status;
        private String reason;
        private PatientResponse patient;
        private DoctorResponse doctor;

        public AppointmentDtoBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public AppointmentDtoBuilder patientId(Long patientId) {
            this.patientId = patientId;
            return this;
        }

        public AppointmentDtoBuilder doctorId(Long doctorId) {
            this.doctorId = doctorId;
            return this;
        }

        public AppointmentDtoBuilder appointmentDate(LocalDate appointmentDate) {
            this.appointmentDate = appointmentDate;
            return this;
        }

        public AppointmentDtoBuilder appointmentTime(LocalTime appointmentTime) {
            this.appointmentTime = appointmentTime;
            return this;
        }

        public AppointmentDtoBuilder status(AppointmentStatus status) {
            this.status = status;
            return this;
        }

        public AppointmentDtoBuilder reason(String reason) {
            this.reason = reason;
            return this;
        }

        public AppointmentDtoBuilder patient(PatientResponse patient) {
            this.patient = patient;
            return this;
        }

        public AppointmentDtoBuilder doctor(DoctorResponse doctor) {
            this.doctor = doctor;
            return this;
        }

        public AppointmentDto build() {
            return new AppointmentDto(id, patientId, doctorId, appointmentDate, appointmentTime, status, reason, patient, doctor);
        }
    }
}
