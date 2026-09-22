package com.curesync.doctor.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public class CreateDoctorRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Specialization is required")
    private String specialization;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone is required")
    private String phone;

    private String facility;

    @NotNull(message = "Consultation fee is required")
    @Positive(message = "Consultation fee must be greater than zero")
    private BigDecimal consultationFee;

    private Long userId;

    public CreateDoctorRequest() {
    }

    public CreateDoctorRequest(String name, String specialization, String email, String phone, String facility, BigDecimal consultationFee, Long userId) {
        this.name = name;
        this.specialization = specialization;
        this.email = email;
        this.phone = phone;
        this.facility = facility;
        this.consultationFee = consultationFee;
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getFacility() {
        return facility;
    }

    public void setFacility(String facility) {
        this.facility = facility;
    }

    public BigDecimal getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(BigDecimal consultationFee) {
        this.consultationFee = consultationFee;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public static CreateDoctorRequestBuilder builder() {
        return new CreateDoctorRequestBuilder();
    }

    public static class CreateDoctorRequestBuilder {
        private String name;
        private String specialization;
        private String email;
        private String phone;
        private String facility;
        private BigDecimal consultationFee;
        private Long userId;

        public CreateDoctorRequestBuilder name(String name) {
            this.name = name;
            return this;
        }

        public CreateDoctorRequestBuilder specialization(String specialization) {
            this.specialization = specialization;
            return this;
        }

        public CreateDoctorRequestBuilder email(String email) {
            this.email = email;
            return this;
        }

        public CreateDoctorRequestBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public CreateDoctorRequestBuilder facility(String facility) {
            this.facility = facility;
            return this;
        }

        public CreateDoctorRequestBuilder consultationFee(BigDecimal consultationFee) {
            this.consultationFee = consultationFee;
            return this;
        }

        public CreateDoctorRequestBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public CreateDoctorRequest build() {
            return new CreateDoctorRequest(name, specialization, email, phone, facility, consultationFee, userId);
        }
    }
}
