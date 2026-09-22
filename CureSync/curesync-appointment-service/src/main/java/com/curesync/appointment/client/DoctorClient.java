package com.curesync.appointment.client;

import com.curesync.appointment.dto.DoctorResponse;
import com.curesync.appointment.exception.AppointmentException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.LocalTime;

@Component
public class DoctorClient {

    @Autowired
    private RestTemplate restTemplate;

    private static final String DOCTOR_SERVICE_URL = "http://curesync-doctor-service/api/doctors";
    private static final String SCHEDULE_SERVICE_URL = "http://curesync-doctor-service/api/schedules";

    public DoctorResponse getDoctorById(Long doctorId) {
        try {
            return restTemplate.getForObject(DOCTOR_SERVICE_URL + "/" + doctorId, DoctorResponse.class);
        } catch (Exception e) {
            throw new AppointmentException("Failed to fetch doctor with ID " + doctorId + ": " + e.getMessage());
        }
    }

    public void reserveSlot(Long doctorId, LocalDate date, LocalTime startTime) {
        try {
            String url = String.format("%s/reserve?doctorId=%d&date=%s&startTime=%s",
                    SCHEDULE_SERVICE_URL, doctorId, date.toString(), startTime.toString());
            restTemplate.postForLocation(url, null);
        } catch (Exception e) {
            throw new AppointmentException("Failed to reserve schedule slot for doctor " + doctorId + " on " + date + " at " + startTime + ": " + e.getMessage());
        }
    }

    public void releaseSlot(Long doctorId, LocalDate date, LocalTime startTime) {
        try {
            String url = String.format("%s/release?doctorId=%d&date=%s&startTime=%s",
                    SCHEDULE_SERVICE_URL, doctorId, date.toString(), startTime.toString());
            restTemplate.postForLocation(url, null);
        } catch (Exception e) {
            // Log warning but don't break flow if release fails
        }
    }
}
