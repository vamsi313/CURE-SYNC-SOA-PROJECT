package com.curesync.appointment.client;

import com.curesync.appointment.dto.BillingRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class BillingClient {

    private static final Logger log = LoggerFactory.getLogger(BillingClient.class);

    @Autowired
    private RestTemplate restTemplate;

    private static final String BILLING_SERVICE_URL = "http://curesync-billing-service/api/billings";

    public void createInvoice(BillingRequest request) {
        try {
            restTemplate.postForObject(BILLING_SERVICE_URL, request, Object.class);
            log.info("Invoice generation request sent successfully for appointment ID: {}", request.getAppointmentId());
        } catch (Exception e) {
            log.error("Failed to generate invoice for appointment ID {}: {}", request.getAppointmentId(), e.getMessage());
        }
    }
}
