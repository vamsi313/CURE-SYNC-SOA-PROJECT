package com.curesync.doctor.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "doctors")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String specialization;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String phone;

    private String facility;

    @Column(nullable = false)
    private BigDecimal consultationFee;

    private Long userId;

    public Doctor() {}

    public Doctor(Long id, String name, String specialization, String email, String phone, String facility, BigDecimal consultationFee, Long userId) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.email = email;
        this.phone = phone;
        this.facility = facility;
        this.consultationFee = consultationFee;
        this.userId = userId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getFacility() { return facility; }
    public void setFacility(String facility) { this.facility = facility; }
    public BigDecimal getConsultationFee() { return consultationFee; }
    public void setConsultationFee(BigDecimal consultationFee) { this.consultationFee = consultationFee; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public static DoctorBuilder builder() { return new DoctorBuilder(); }

    public static class DoctorBuilder {
        private Long id;
        private String name;
        private String specialization;
        private String email;
        private String phone;
        private String facility;
        private BigDecimal consultationFee;
        private Long userId;

        public DoctorBuilder id(Long id) { this.id = id; return this; }
        public DoctorBuilder name(String name) { this.name = name; return this; }
        public DoctorBuilder specialization(String specialization) { this.specialization = specialization; return this; }
        public DoctorBuilder email(String email) { this.email = email; return this; }
        public DoctorBuilder phone(String phone) { this.phone = phone; return this; }
        public DoctorBuilder facility(String facility) { this.facility = facility; return this; }
        public DoctorBuilder consultationFee(BigDecimal consultationFee) { this.consultationFee = consultationFee; return this; }
        public DoctorBuilder userId(Long userId) { this.userId = userId; return this; }

        public Doctor build() {
            return new Doctor(id, name, specialization, email, phone, facility, consultationFee, userId);
        }
    }
}
