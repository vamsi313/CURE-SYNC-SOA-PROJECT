package com.curesync.appointment.client;

import com.curesync.appointment.dto.PatientResponse;
import com.curesync.appointment.exception.AppointmentException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class PatientClient {

    @Autowired
    private RestTemplate restTemplate;

    private static final String PATIENT_SERVICE_URL = "http://curesync-patient-service/api/patients";

    public PatientResponse getPatientById(Long patientId) {
        try {
            return restTemplate.getForObject(PATIENT_SERVICE_URL + "/" + patientId, PatientResponse.class);
        } catch (Exception e) {
            // Fallback when patient service is not running or disabled
            PatientResponse fallback = new PatientResponse();
            fallback.setId(patientId);
            fallback.setName("Patient #" + patientId);
            fallback.setEmail("patient" + patientId + "@curesync.com");
            return fallback;
        }
    }
}
