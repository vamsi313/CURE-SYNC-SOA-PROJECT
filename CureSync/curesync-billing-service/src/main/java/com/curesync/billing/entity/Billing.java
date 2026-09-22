package com.curesync.billing.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "billings")
public class Billing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Long appointmentId;

    @Column(nullable = false)
    private Long patientId;

    @Column(nullable = false)
    private Long doctorId;

    @Column(nullable = false)
    private BigDecimal consultationFee;

    private BigDecimal additionalCharges;

    @Column(nullable = false)
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus paymentStatus;

    private LocalDateTime generatedDate;

    public Billing() {}

    public Billing(Long id, Long appointmentId, Long patientId, Long doctorId, BigDecimal consultationFee, BigDecimal additionalCharges, BigDecimal totalAmount, PaymentStatus paymentStatus, LocalDateTime generatedDate) {
        this.id = id;
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.consultationFee = consultationFee;
        this.additionalCharges = additionalCharges;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
        this.generatedDate = generatedDate;
    }

    @PrePersist
    protected void onCreate() {
        this.generatedDate = LocalDateTime.now();
        if (this.additionalCharges == null) {
            this.additionalCharges = BigDecimal.ZERO;
        }
        if (this.consultationFee == null) {
            this.consultationFee = BigDecimal.ZERO;
        }
        this.totalAmount = this.consultationFee.add(this.additionalCharges);
        if (this.paymentStatus == null) {
            this.paymentStatus = PaymentStatus.PENDING;
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getAppointmentId() { return appointmentId; }
    public void setAppointmentId(Long appointmentId) { this.appointmentId = appointmentId; }
    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }
    public BigDecimal getConsultationFee() { return consultationFee; }
    public void setConsultationFee(BigDecimal consultationFee) { this.consultationFee = consultationFee; }
    public BigDecimal getAdditionalCharges() { return additionalCharges; }
    public void setAdditionalCharges(BigDecimal additionalCharges) { this.additionalCharges = additionalCharges; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(PaymentStatus paymentStatus) { this.paymentStatus = paymentStatus; }
    public LocalDateTime getGeneratedDate() { return generatedDate; }
    public void setGeneratedDate(LocalDateTime generatedDate) { this.generatedDate = generatedDate; }

    public static BillingBuilder builder() { return new BillingBuilder(); }

    public static class BillingBuilder {
        private Long id;
        private Long appointmentId;
        private Long patientId;
        private Long doctorId;
        private BigDecimal consultationFee;
        private BigDecimal additionalCharges;
        private BigDecimal totalAmount;
        private PaymentStatus paymentStatus;
        private LocalDateTime generatedDate;

        public BillingBuilder id(Long id) { this.id = id; return this; }
        public BillingBuilder appointmentId(Long appointmentId) { this.appointmentId = appointmentId; return this; }
        public BillingBuilder patientId(Long patientId) { this.patientId = patientId; return this; }
        public BillingBuilder doctorId(Long doctorId) { this.doctorId = doctorId; return this; }
        public BillingBuilder consultationFee(BigDecimal consultationFee) { this.consultationFee = consultationFee; return this; }
        public BillingBuilder additionalCharges(BigDecimal additionalCharges) { this.additionalCharges = additionalCharges; return this; }
        public BillingBuilder totalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; return this; }
        public BillingBuilder paymentStatus(PaymentStatus paymentStatus) { this.paymentStatus = paymentStatus; return this; }
        public BillingBuilder generatedDate(LocalDateTime generatedDate) { this.generatedDate = generatedDate; return this; }

        public Billing build() {
            return new Billing(id, appointmentId, patientId, doctorId, consultationFee, additionalCharges, totalAmount, paymentStatus, generatedDate);
        }
    }
}
