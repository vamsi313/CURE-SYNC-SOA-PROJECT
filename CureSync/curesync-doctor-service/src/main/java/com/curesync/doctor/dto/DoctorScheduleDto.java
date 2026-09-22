package com.curesync.doctor.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class DoctorScheduleDto {
    private Long id;
    private Long doctorId;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private boolean available;

    public DoctorScheduleDto() {
    }

    public DoctorScheduleDto(Long id, Long doctorId, LocalDate date, LocalTime startTime, LocalTime endTime, boolean available) {
        this.id = id;
        this.doctorId = doctorId;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.available = available;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public static DoctorScheduleDtoBuilder builder() {
        return new DoctorScheduleDtoBuilder();
    }

    public static class DoctorScheduleDtoBuilder {
        private Long id;
        private Long doctorId;
        private LocalDate date;
        private LocalTime startTime;
        private LocalTime endTime;
        private boolean available;

        public DoctorScheduleDtoBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public DoctorScheduleDtoBuilder doctorId(Long doctorId) {
            this.doctorId = doctorId;
            return this;
        }

        public DoctorScheduleDtoBuilder date(LocalDate date) {
            this.date = date;
            return this;
        }

        public DoctorScheduleDtoBuilder startTime(LocalTime startTime) {
            this.startTime = startTime;
            return this;
        }

        public DoctorScheduleDtoBuilder endTime(LocalTime endTime) {
            this.endTime = endTime;
            return this;
        }

        public DoctorScheduleDtoBuilder available(boolean available) {
            this.available = available;
            return this;
        }

        public DoctorScheduleDto build() {
            return new DoctorScheduleDto(id, doctorId, date, startTime, endTime, available);
        }
    }
}
