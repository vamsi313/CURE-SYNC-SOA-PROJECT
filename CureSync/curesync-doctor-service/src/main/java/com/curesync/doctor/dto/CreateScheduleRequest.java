package com.curesync.doctor.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;

public class CreateScheduleRequest {

    @NotNull(message = "Doctor ID is required")
    private Long doctorId;

    @NotNull(message = "Date is required")
    private LocalDate date;

    @NotNull(message = "Start time is required")
    private LocalTime startTime;

    @NotNull(message = "End time is required")
    private LocalTime endTime;

    private Boolean available = true;

    public CreateScheduleRequest() {
    }

    public CreateScheduleRequest(Long doctorId, LocalDate date, LocalTime startTime, LocalTime endTime, Boolean available) {
        this.doctorId = doctorId;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.available = available != null ? available : true;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }

    public static CreateScheduleRequestBuilder builder() {
        return new CreateScheduleRequestBuilder();
    }

    public static class CreateScheduleRequestBuilder {
        private Long doctorId;
        private LocalDate date;
        private LocalTime startTime;
        private LocalTime endTime;
        private Boolean available = true;

        public CreateScheduleRequestBuilder doctorId(Long doctorId) {
            this.doctorId = doctorId;
            return this;
        }

        public CreateScheduleRequestBuilder date(LocalDate date) {
            this.date = date;
            return this;
        }

        public CreateScheduleRequestBuilder startTime(LocalTime startTime) {
            this.startTime = startTime;
            return this;
        }

        public CreateScheduleRequestBuilder endTime(LocalTime endTime) {
            this.endTime = endTime;
            return this;
        }

        public CreateScheduleRequestBuilder available(Boolean available) {
            this.available = available;
            return this;
        }

        public CreateScheduleRequest build() {
            return new CreateScheduleRequest(doctorId, date, startTime, endTime, available);
        }
    }
}
