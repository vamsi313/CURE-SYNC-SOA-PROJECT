package com.curesync.doctor.repository;

import com.curesync.doctor.entity.DoctorSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorScheduleRepository extends JpaRepository<DoctorSchedule, Long> {
    List<DoctorSchedule> findByDoctorId(Long doctorId);
    List<DoctorSchedule> findByDoctorIdAndDate(Long doctorId, LocalDate date);
    List<DoctorSchedule> findByDoctorIdAndDateAndAvailableTrue(Long doctorId, LocalDate date);
    List<DoctorSchedule> findByDoctorIdAndAvailableTrue(Long doctorId);
    Optional<DoctorSchedule> findByDoctorIdAndDateAndStartTime(Long doctorId, LocalDate date, LocalTime startTime);
}
