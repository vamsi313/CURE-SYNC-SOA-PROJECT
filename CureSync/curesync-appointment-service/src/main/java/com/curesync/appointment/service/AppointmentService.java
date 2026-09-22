package com.curesync.appointment.service;

import com.curesync.appointment.dto.AppointmentDto;
import com.curesync.appointment.dto.BookAppointmentRequest;
import com.curesync.appointment.entity.AppointmentStatus;

import java.util.List;

public interface AppointmentService {
    AppointmentDto bookAppointment(BookAppointmentRequest request);
    AppointmentDto getAppointmentById(Long id);
    List<AppointmentDto> getAppointmentsByPatient(Long patientId);
    List<AppointmentDto> getAppointmentsByDoctor(Long doctorId);
    List<AppointmentDto> getAllAppointments();
    AppointmentDto updateAppointmentStatus(Long id, AppointmentStatus status);
    void cancelAppointment(Long id);
}
