package com.curesync.doctor.dto;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO representing Doctor details along with consultation fee and available schedule slots.
 */
public class DoctorWithSlotsDto {
    private Long id;
    private String name;
    private String specialization;
    private String email;
    private String phone;
    private String facility;
    private BigDecimal consultationFee;
    private Long userId;
    private List<DoctorScheduleDto> availableSlots;

    public DoctorWithSlotsDto() {
    }

    public DoctorWithSlotsDto(Long id, String name, String specialization, String email, String phone,
                              String facility, BigDecimal consultationFee, Long userId,
                              List<DoctorScheduleDto> availableSlots) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.email = email;
        this.phone = phone;
        this.facility = facility;
        this.consultationFee = consultationFee;
        this.userId = userId;
        this.availableSlots = availableSlots;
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

    public List<DoctorScheduleDto> getAvailableSlots() {
        return availableSlots;
    }

    public void setAvailableSlots(List<DoctorScheduleDto> availableSlots) {
        this.availableSlots = availableSlots;
    }

    public static DoctorWithSlotsDtoBuilder builder() {
        return new DoctorWithSlotsDtoBuilder();
    }

    public static class DoctorWithSlotsDtoBuilder {
        private Long id;
        private String name;
        private String specialization;
        private String email;
        private String phone;
        private String facility;
        private BigDecimal consultationFee;
        private Long userId;
        private List<DoctorScheduleDto> availableSlots;

        public DoctorWithSlotsDtoBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public DoctorWithSlotsDtoBuilder name(String name) {
            this.name = name;
            return this;
        }

        public DoctorWithSlotsDtoBuilder specialization(String specialization) {
            this.specialization = specialization;
            return this;
        }

        public DoctorWithSlotsDtoBuilder email(String email) {
            this.email = email;
            return this;
        }

        public DoctorWithSlotsDtoBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public DoctorWithSlotsDtoBuilder facility(String facility) {
            this.facility = facility;
            return this;
        }

        public DoctorWithSlotsDtoBuilder consultationFee(BigDecimal consultationFee) {
            this.consultationFee = consultationFee;
            return this;
        }

        public DoctorWithSlotsDtoBuilder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public DoctorWithSlotsDtoBuilder availableSlots(List<DoctorScheduleDto> availableSlots) {
            this.availableSlots = availableSlots;
            return this;
        }

        public DoctorWithSlotsDto build() {
            return new DoctorWithSlotsDto(id, name, specialization, email, phone, facility, consultationFee, userId, availableSlots);
        }
    }
}
