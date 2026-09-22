package com.curesync.billing.client;

import com.curesync.billing.dto.NotificationRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class NotificationClient {

    private static final Logger log = LoggerFactory.getLogger(NotificationClient.class);

    @Autowired
    private RestTemplate restTemplate;

    private static final String NOTIFICATION_SERVICE_URL = "http://curesync-notification-service/api/notifications/send";

    public void sendNotification(NotificationRequest request) {
        try {
            restTemplate.postForObject(NOTIFICATION_SERVICE_URL, request, Object.class);
            log.info("Billing notification sent successfully to {}", request.getRecipient());
        } catch (Exception e) {
            log.error("Failed to send billing notification to {}: {}", request.getRecipient(), e.getMessage());
        }
    }
}
