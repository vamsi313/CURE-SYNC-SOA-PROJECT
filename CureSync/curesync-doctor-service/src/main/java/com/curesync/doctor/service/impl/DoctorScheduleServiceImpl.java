package com.curesync.doctor.service.impl;

import com.curesync.doctor.dto.CreateScheduleRequest;
import com.curesync.doctor.dto.DoctorScheduleDto;
import com.curesync.doctor.entity.DoctorSchedule;
import com.curesync.doctor.exception.ResourceNotFoundException;
import com.curesync.doctor.exception.ScheduleConflictException;
import com.curesync.doctor.repository.DoctorRepository;
import com.curesync.doctor.repository.DoctorScheduleRepository;
import com.curesync.doctor.service.DoctorScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DoctorScheduleServiceImpl implements DoctorScheduleService {

    @Autowired
    private DoctorScheduleRepository scheduleRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public DoctorScheduleDto createSchedule(CreateScheduleRequest request) {
        if (!doctorRepository.existsById(request.getDoctorId())) {
            throw new ResourceNotFoundException("Doctor not found with id: " + request.getDoctorId());
        }

        Optional<DoctorSchedule> existing = scheduleRepository.findByDoctorIdAndDateAndStartTime(
                request.getDoctorId(), request.getDate(), request.getStartTime());
        if (existing.isPresent()) {
            throw new ScheduleConflictException("Schedule slot already exists for doctor on date " +
                    request.getDate() + " at " + request.getStartTime());
        }

        DoctorSchedule schedule = DoctorSchedule.builder()
                .doctorId(request.getDoctorId())
                .date(request.getDate())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .available(request.getAvailable() != null ? request.getAvailable() : true)
                .build();

        DoctorSchedule saved = scheduleRepository.save(schedule);
        return mapToDto(saved);
    }

    @Override
    public List<DoctorScheduleDto> getSchedulesByDoctor(Long doctorId) {
        return scheduleRepository.findByDoctorId(doctorId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<DoctorScheduleDto> getAvailableSchedules(Long doctorId, LocalDate date) {
        return scheduleRepository.findByDoctorIdAndDateAndAvailableTrue(doctorId, date).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public DoctorScheduleDto updateAvailability(Long scheduleId, boolean available) {
        DoctorSchedule schedule = scheduleRepository.findById(scheduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Schedule not found with id: " + scheduleId));

        schedule.setAvailable(available);
        DoctorSchedule updated = scheduleRepository.save(schedule);
        return mapToDto(updated);
    }

    @Override
    public DoctorScheduleDto getScheduleSlot(Long doctorId, LocalDate date, LocalTime startTime) {
        DoctorSchedule schedule = scheduleRepository.findByDoctorIdAndDateAndStartTime(doctorId, date, startTime)
                .orElseThrow(() -> new ResourceNotFoundException("No schedule slot found for doctor " + doctorId +
                        " on " + date + " at " + startTime));
        return mapToDto(schedule);
    }

    @Override
    public void reserveSlot(Long doctorId, LocalDate date, LocalTime startTime) {
        DoctorSchedule schedule = scheduleRepository.findByDoctorIdAndDateAndStartTime(doctorId, date, startTime)
                .orElseThrow(() -> new ResourceNotFoundException("No schedule slot found for doctor " + doctorId +
                        " on " + date + " at " + startTime));

        if (!schedule.isAvailable()) {
            throw new ScheduleConflictException("Doctor slot is already booked or unavailable on " + date + " at " + startTime);
        }

        schedule.setAvailable(false);
        scheduleRepository.save(schedule);
    }

    @Override
    public void releaseSlot(Long doctorId, LocalDate date, LocalTime startTime) {
        scheduleRepository.findByDoctorIdAndDateAndStartTime(doctorId, date, startTime).ifPresent(schedule -> {
            schedule.setAvailable(true);
            scheduleRepository.save(schedule);
        });
    }

    private DoctorScheduleDto mapToDto(DoctorSchedule schedule) {
        return DoctorScheduleDto.builder()
                .id(schedule.getId())
                .doctorId(schedule.getDoctorId())
                .date(schedule.getDate())
                .startTime(schedule.getStartTime())
                .endTime(schedule.getEndTime())
                .available(schedule.isAvailable())
                .build();
    }
}
