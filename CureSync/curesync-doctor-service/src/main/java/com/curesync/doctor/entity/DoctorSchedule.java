package com.curesync.doctor.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "doctor_schedules")
public class DoctorSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long doctorId;

    @Column(nullable = false)
    private LocalDate date;

    @Column(nullable = false)
    private LocalTime startTime;

    @Column(nullable = false)
    private LocalTime endTime;

    @Column(nullable = false)
    private boolean available = true;

    public DoctorSchedule() {}

    public DoctorSchedule(Long id, Long doctorId, LocalDate date, LocalTime startTime, LocalTime endTime, Boolean available) {
        this.id = id;
        this.doctorId = doctorId;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.available = available != null ? available : true;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }
    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public static DoctorScheduleBuilder builder() { return new DoctorScheduleBuilder(); }

    public static class DoctorScheduleBuilder {
        private Long id;
        private Long doctorId;
        private LocalDate date;
        private LocalTime startTime;
        private LocalTime endTime;
        private boolean available = true;

        public DoctorScheduleBuilder id(Long id) { this.id = id; return this; }
        public DoctorScheduleBuilder doctorId(Long doctorId) { this.doctorId = doctorId; return this; }
        public DoctorScheduleBuilder date(LocalDate date) { this.date = date; return this; }
        public DoctorScheduleBuilder startTime(LocalTime startTime) { this.startTime = startTime; return this; }
        public DoctorScheduleBuilder endTime(LocalTime endTime) { this.endTime = endTime; return this; }
        public DoctorScheduleBuilder available(boolean available) { this.available = available; return this; }

        public DoctorSchedule build() {
            return new DoctorSchedule(id, doctorId, date, startTime, endTime, available);
        }
    }
}
