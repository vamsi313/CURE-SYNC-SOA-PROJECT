package com.curesync.doctor.service;

import com.curesync.doctor.dto.CreateDoctorRequest;
import com.curesync.doctor.dto.DoctorDto;
import com.curesync.doctor.dto.DoctorWithSlotsDto;

import java.util.List;

public interface DoctorService {
    DoctorDto createDoctor(CreateDoctorRequest request);
    DoctorDto getDoctorById(Long id);
    DoctorDto getDoctorByEmail(String email);
    DoctorDto getDoctorByUserId(Long userId);
    List<DoctorDto> getAllDoctors();
    List<DoctorDto> searchBySpecialization(String specialization);
    List<DoctorWithSlotsDto> getDoctorsWithAvailableSlotsBySpecialization(String specialization);
    List<DoctorWithSlotsDto> getGeneralPhysiciansWithSlots();
    DoctorDto updateDoctor(Long id, CreateDoctorRequest request);
    void deleteDoctor(Long id);
}
