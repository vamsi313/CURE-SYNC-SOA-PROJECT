package com.curesync.appointment.service.impl;

import com.curesync.appointment.client.*;
import com.curesync.appointment.dto.*;
import com.curesync.appointment.entity.Appointment;
import com.curesync.appointment.entity.AppointmentStatus;
import com.curesync.appointment.exception.AppointmentException;
import com.curesync.appointment.repository.AppointmentRepository;
import com.curesync.appointment.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientClient patientClient;

    @Autowired
    private DoctorClient doctorClient;

    @Autowired
    private BillingClient billingClient;

    @Autowired
    private NotificationClient notificationClient;

    @Override
    public AppointmentDto bookAppointment(BookAppointmentRequest request) {
        // 1. Verify Doctor existence via Inter-Service call to Doctor Service
        DoctorResponse doctor = doctorClient.getDoctorById(request.getDoctorId());
        if (doctor == null) {
            throw new AppointmentException("Doctor not found with ID: " + request.getDoctorId());
        }

        // 2. Double Booking Prevention check in Appointment Repository
        boolean isAlreadyBooked = appointmentRepository.existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNot(
                request.getDoctorId(), request.getAppointmentDate(), request.getAppointmentTime(), AppointmentStatus.CANCELLED);

        if (isAlreadyBooked) {
            throw new AppointmentException("Doctor " + doctor.getName() + " already has an active appointment on "
                    + request.getAppointmentDate() + " at " + request.getAppointmentTime());
        }

        // 3. Reserve schedule slot in Doctor Service via Inter-Service call
        doctorClient.reserveSlot(request.getDoctorId(), request.getAppointmentDate(), request.getAppointmentTime());

        // 4. Save Appointment entity
        Appointment appointment = Appointment.builder()
                .patientId(request.getPatientId())
                .doctorId(request.getDoctorId())
                .appointmentDate(request.getAppointmentDate())
                .appointmentTime(request.getAppointmentTime())
                .status(AppointmentStatus.SCHEDULED)
                .reason(request.getReason())
                .build();

        Appointment saved = appointmentRepository.save(appointment);

        // 5. Trigger Billing invoice creation via Inter-Service call to Billing Service
        BillingRequest billingRequest = BillingRequest.builder()
                .appointmentId(saved.getId())
                .patientId(saved.getPatientId())
                .doctorId(saved.getDoctorId())
                .consultationFee(doctor.getConsultationFee() != null ? doctor.getConsultationFee() : BigDecimal.ZERO)
                .additionalCharges(BigDecimal.ZERO)
                .build();
        billingClient.createInvoice(billingRequest);

        // Fetch patient details gracefully (fallback used if patient-service is not running)
        PatientResponse patient = patientClient.getPatientById(request.getPatientId());

        return mapToDto(saved, patient, doctor);
    }

    @Override
    public AppointmentDto getAppointmentById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new AppointmentException("Appointment not found with ID: " + id));

        PatientResponse patient = patientClient.getPatientById(appointment.getPatientId());
        DoctorResponse doctor = doctorClient.getDoctorById(appointment.getDoctorId());

        return mapToDto(appointment, patient, doctor);
    }

    @Override
    public List<AppointmentDto> getAppointmentsByPatient(Long patientId) {
        return appointmentRepository.findByPatientId(patientId).stream()
                .map(this::mapToDtoSimple)
                .collect(Collectors.toList());
    }

    @Override
    public List<AppointmentDto> getAppointmentsByDoctor(Long doctorId) {
        return appointmentRepository.findByDoctorId(doctorId).stream()
                .map(this::mapToDtoSimple)
                .collect(Collectors.toList());
    }

    @Override
    public List<AppointmentDto> getAllAppointments() {
        return appointmentRepository.findAll().stream()
                .map(this::mapToDtoSimple)
                .collect(Collectors.toList());
    }

    @Override
    public AppointmentDto updateAppointmentStatus(Long id, AppointmentStatus status) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new AppointmentException("Appointment not found with ID: " + id));

        appointment.setStatus(status);
        Appointment updated = appointmentRepository.save(appointment);

        if (status == AppointmentStatus.CANCELLED) {
            doctorClient.releaseSlot(updated.getDoctorId(), updated.getAppointmentDate(), updated.getAppointmentTime());
        }

        return mapToDtoSimple(updated);
    }

    @Override
    public void cancelAppointment(Long id) {
        updateAppointmentStatus(id, AppointmentStatus.CANCELLED);
    }

    private AppointmentDto mapToDto(Appointment appointment, PatientResponse patient, DoctorResponse doctor) {
        return AppointmentDto.builder()
                .id(appointment.getId())
                .patientId(appointment.getPatientId())
                .doctorId(appointment.getDoctorId())
                .appointmentDate(appointment.getAppointmentDate())
                .appointmentTime(appointment.getAppointmentTime())
                .status(appointment.getStatus())
                .reason(appointment.getReason())
                .patient(patient)
                .doctor(doctor)
                .build();
    }

    private AppointmentDto mapToDtoSimple(Appointment appointment) {
        return AppointmentDto.builder()
                .id(appointment.getId())
                .patientId(appointment.getPatientId())
                .doctorId(appointment.getDoctorId())
                .appointmentDate(appointment.getAppointmentDate())
                .appointmentTime(appointment.getAppointmentTime())
                .status(appointment.getStatus())
                .reason(appointment.getReason())
                .build();
    }
}
