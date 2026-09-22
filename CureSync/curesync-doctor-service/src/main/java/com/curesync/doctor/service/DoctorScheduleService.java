package com.curesync.doctor.service;

import com.curesync.doctor.dto.CreateScheduleRequest;
import com.curesync.doctor.dto.DoctorScheduleDto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface DoctorScheduleService {
    DoctorScheduleDto createSchedule(CreateScheduleRequest request);
    List<DoctorScheduleDto> getSchedulesByDoctor(Long doctorId);
    List<DoctorScheduleDto> getAvailableSchedules(Long doctorId, LocalDate date);
    DoctorScheduleDto updateAvailability(Long scheduleId, boolean available);
    DoctorScheduleDto getScheduleSlot(Long doctorId, LocalDate date, LocalTime startTime);
    void reserveSlot(Long doctorId, LocalDate date, LocalTime startTime);
    void releaseSlot(Long doctorId, LocalDate date, LocalTime startTime);
}
