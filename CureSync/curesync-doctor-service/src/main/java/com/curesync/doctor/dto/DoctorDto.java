package com.curesync.doctor.dto;

import java.math.BigDecimal;

public class DoctorDto {
    private Long id;
    private String name;
    private String specialization;
    private String email;
    private String phone;
    private String facility;
    private BigDecimal consultationFee;
    private Long userId;

    public DoctorDto() {
    }

    public DoctorDto(Long id, String name, String specialization, String email, String phone, String facility, BigDecimal consultationFee, Long userId) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.email = email;
        this.phone = phone;
        this.facility = facility;
        this.consultationFee = consultationFee;
        this.userId = userId;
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

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public static DoctorDtoBuilder builder() {
        return new DoctorDtoBuilder();
    }

    public static class DoctorDtoBuilder {
        private Long id;
        private String name;
        private String specialization;
        private String email;
        private String phone;
        private String facility;
        private BigDecimal consultationFee;
        private Long userId;

        public DoctorDtoBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public DoctorDtoBuilder name(String name) {
            this.name = name;
            return this;
        }

        public DoctorDtoBuilder specialization(String specialization) {
            this.specialization = specialization;
            return this;
        }

        public DoctorDtoBuilder email(String email) {
            this.email = email;
            return this;
        }

        public DoctorDtoBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public DoctorDtoBuilder facility(String facility) {
            this.facility = facility;
            return this;
        }

        public DoctorDtoBuilder consultationFee(BigDecimal consultationFee) {
            this.consultationFee = consultationFee;
            return this;
        }

        public DoctorDtoBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public DoctorDto build() {
            return new DoctorDto(id, name, specialization, email, phone, facility, consultationFee, userId);
        }
    }
}
