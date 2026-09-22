package com.curesync.appointment.dto;

import java.math.BigDecimal;

public class DoctorResponse {
    private Long id;
    private String name;
    private String specialization;
    private String email;
    private String phone;
    private String facility;
    private BigDecimal consultationFee;

    public DoctorResponse() {
    }

    public DoctorResponse(Long id, String name, String specialization, String email, String phone, String facility, BigDecimal consultationFee) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.email = email;
        this.phone = phone;
        this.facility = facility;
        this.consultationFee = consultationFee;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public static DoctorResponseBuilder builder() {
        return new DoctorResponseBuilder();
    }

    public static class DoctorResponseBuilder {
        private Long id;
        private String name;
        private String specialization;
        private String email;
        private String phone;
        private String facility;
        private BigDecimal consultationFee;

        public DoctorResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public DoctorResponseBuilder name(String name) {
            this.name = name;
            return this;
        }

        public DoctorResponseBuilder specialization(String specialization) {
            this.specialization = specialization;
            return this;
        }

        public DoctorResponseBuilder email(String email) {
            this.email = email;
            return this;
        }

        public DoctorResponseBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public DoctorResponseBuilder facility(String facility) {
            this.facility = facility;
            return this;
        }

        public DoctorResponseBuilder consultationFee(BigDecimal consultationFee) {
            this.consultationFee = consultationFee;
            return this;
        }

        public DoctorResponse build() {
            return new DoctorResponse(id, name, specialization, email, phone, facility, consultationFee);
        }
    }
}
