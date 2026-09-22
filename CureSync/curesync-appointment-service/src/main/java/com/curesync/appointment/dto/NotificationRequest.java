package com.curesync.appointment.dto;

public class NotificationRequest {
    private String recipient;
    private String subject;
    private String message;
    private String type; // EMAIL or SMS

    public NotificationRequest() {
    }

    public NotificationRequest(String recipient, String subject, String message, String type) {
        this.recipient = recipient;
        this.subject = subject;
        this.message = message;
        this.type = type;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public static NotificationRequestBuilder builder() {
        return new NotificationRequestBuilder();
    }

    public static class NotificationRequestBuilder {
        private String recipient;
        private String subject;
        private String message;
        private String type;

        public NotificationRequestBuilder recipient(String recipient) {
            this.recipient = recipient;
            return this;
        }

        public NotificationRequestBuilder subject(String subject) {
            this.subject = subject;
            return this;
        }

        public NotificationRequestBuilder message(String message) {
            this.message = message;
            return this;
        }

        public NotificationRequestBuilder type(String type) {
            this.type = type;
            return this;
        }

        public NotificationRequest build() {
            return new NotificationRequest(recipient, subject, message, type);
        }
    }
}
