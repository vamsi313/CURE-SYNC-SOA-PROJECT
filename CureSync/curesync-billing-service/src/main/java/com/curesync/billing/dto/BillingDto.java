package com.curesync.billing.dto;

import com.curesync.billing.entity.PaymentStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BillingDto {
    private Long id;
    private Long appointmentId;
    private Long patientId;
    private Long doctorId;
    private BigDecimal consultationFee;
    private BigDecimal additionalCharges;
    private BigDecimal totalAmount;
    private PaymentStatus paymentStatus;
    private LocalDateTime generatedDate;

    public BillingDto() {
    }

    public BillingDto(Long id, Long appointmentId, Long patientId, Long doctorId, BigDecimal consultationFee, BigDecimal additionalCharges, BigDecimal totalAmount, PaymentStatus paymentStatus, LocalDateTime generatedDate) {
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(Long appointmentId) {
        this.appointmentId = appointmentId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public BigDecimal getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(BigDecimal consultationFee) {
        this.consultationFee = consultationFee;
    }

    public BigDecimal getAdditionalCharges() {
        return additionalCharges;
    }

    public void setAdditionalCharges(BigDecimal additionalCharges) {
        this.additionalCharges = additionalCharges;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public LocalDateTime getGeneratedDate() {
        return generatedDate;
    }

    public void setGeneratedDate(LocalDateTime generatedDate) {
        this.generatedDate = generatedDate;
    }

    public static BillingDtoBuilder builder() {
        return new BillingDtoBuilder();
    }

    public static class BillingDtoBuilder {
        private Long id;
        private Long appointmentId;
        private Long patientId;
        private Long doctorId;
        private BigDecimal consultationFee;
        private BigDecimal additionalCharges;
        private BigDecimal totalAmount;
        private PaymentStatus paymentStatus;
        private LocalDateTime generatedDate;

        public BillingDtoBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public BillingDtoBuilder appointmentId(Long appointmentId) {
            this.appointmentId = appointmentId;
            return this;
        }

        public BillingDtoBuilder patientId(Long patientId) {
            this.patientId = patientId;
            return this;
        }

        public BillingDtoBuilder doctorId(Long doctorId) {
            this.doctorId = doctorId;
            return this;
        }

        public BillingDtoBuilder consultationFee(BigDecimal consultationFee) {
            this.consultationFee = consultationFee;
            return this;
        }

        public BillingDtoBuilder additionalCharges(BigDecimal additionalCharges) {
            this.additionalCharges = additionalCharges;
            return this;
        }

        public BillingDtoBuilder totalAmount(BigDecimal totalAmount) {
            this.totalAmount = totalAmount;
            return this;
        }

        public BillingDtoBuilder paymentStatus(PaymentStatus paymentStatus) {
            this.paymentStatus = paymentStatus;
            return this;
        }

        public BillingDtoBuilder generatedDate(LocalDateTime generatedDate) {
            this.generatedDate = generatedDate;
            return this;
        }

        public BillingDto build() {
            return new BillingDto(id, appointmentId, patientId, doctorId, consultationFee, additionalCharges, totalAmount, paymentStatus, generatedDate);
        }
    }
}
