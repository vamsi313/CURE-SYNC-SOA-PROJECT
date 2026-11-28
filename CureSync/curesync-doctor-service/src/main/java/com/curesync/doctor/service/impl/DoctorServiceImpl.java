package com.curesync.doctor.service.impl;

import com.curesync.doctor.dto.CreateDoctorRequest;
import com.curesync.doctor.dto.DoctorDto;
import com.curesync.doctor.dto.DoctorScheduleDto;
import com.curesync.doctor.dto.DoctorWithSlotsDto;
import com.curesync.doctor.entity.Doctor;
import com.curesync.doctor.exception.ResourceNotFoundException;
import com.curesync.doctor.repository.DoctorRepository;
import com.curesync.doctor.repository.DoctorScheduleRepository;
import com.curesync.doctor.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DoctorScheduleRepository doctorScheduleRepository;

    @Override
    public DoctorDto createDoctor(CreateDoctorRequest request) {
        if (doctorRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Doctor with email " + request.getEmail() + " already exists");
        }

        Doctor doctor = Doctor.builder()
                .name(request.getName())
                .specialization(request.getSpecialization())
                .email(request.getEmail())
                .phone(request.getPhone())
                .facility(request.getFacility())
                .consultationFee(request.getConsultationFee())
                .userId(request.getUserId())
                .build();

        Doctor saved = doctorRepository.save(doctor);
        return mapToDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public DoctorDto getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
        return mapToDto(doctor);
    }

    @Override
    @Transactional(readOnly = true)
    public DoctorDto getDoctorByEmail(String email) {
        Doctor doctor = doctorRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with email: " + email));
        return mapToDto(doctor);
    }

    @Override
    @Transactional(readOnly = true)
    public DoctorDto getDoctorByUserId(Long userId) {
        Doctor doctor = doctorRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found for userId: " + userId));
        return mapToDto(doctor);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DoctorDto> getAllDoctors() {
        return doctorRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DoctorDto> searchBySpecialization(String specialization) {
        return doctorRepository.findBySpecializationContainingIgnoreCase(specialization).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DoctorWithSlotsDto> getDoctorsWithAvailableSlotsBySpecialization(String specialization) {
        List<Doctor> doctors = doctorRepository.findBySpecializationContainingIgnoreCase(specialization);

        // Fallback: If "General Physician" search yields no direct match, check "General" or "Medicine"
        if (doctors.isEmpty() && specialization != null && specialization.toLowerCase().contains("physician")) {
            doctors = doctorRepository.findBySpecializationContainingIgnoreCase("General");
        }

        return doctors.stream().map(doc -> {
            List<DoctorScheduleDto> availableSlots = doctorScheduleRepository.findByDoctorIdAndAvailableTrue(doc.getId())
                    .stream()
                    .map(s -> new DoctorScheduleDto(s.getId(), s.getDoctorId(), s.getDate(), s.getStartTime(), s.getEndTime(), s.isAvailable()))
                    .collect(Collectors.toList());

            return DoctorWithSlotsDto.builder()
                    .id(doc.getId())
                    .name(doc.getName())
                    .specialization(doc.getSpecialization())
                    .email(doc.getEmail())
                    .phone(doc.getPhone())
                    .facility(doc.getFacility())
                    .consultationFee(doc.getConsultationFee())
                    .userId(doc.getUserId())
                    .availableSlots(availableSlots)
                    .build();
        }).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DoctorWithSlotsDto> getGeneralPhysiciansWithSlots() {
        return getDoctorsWithAvailableSlotsBySpecialization("General Physician");
    }

    @Override
    public DoctorDto updateDoctor(Long id, CreateDoctorRequest request) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));

        doctor.setName(request.getName());
        doctor.setSpecialization(request.getSpecialization());
        doctor.setPhone(request.getPhone());
        doctor.setFacility(request.getFacility());
        doctor.setConsultationFee(request.getConsultationFee());
        if (request.getUserId() != null) {
            doctor.setUserId(request.getUserId());
        }

        Doctor updated = doctorRepository.save(doctor);
        return mapToDto(updated);
    }

    @Override
    public void deleteDoctor(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with id: " + id));
        doctorRepository.delete(doctor);
    }

    private DoctorDto mapToDto(Doctor doctor) {
        return DoctorDto.builder()
                .id(doctor.getId())
                .name(doctor.getName())
                .specialization(doctor.getSpecialization())
                .email(doctor.getEmail())
                .phone(doctor.getPhone())
                .facility(doctor.getFacility())
                .consultationFee(doctor.getConsultationFee())
                .userId(doctor.getUserId())
                .build();
    }
}
