package com.curesync.appointment.dto;

import java.math.BigDecimal;

public class BillingRequest {
    private Long appointmentId;
    private Long patientId;
    private Long doctorId;
    private BigDecimal consultationFee;
    private BigDecimal additionalCharges;

    public BillingRequest() {
    }

    public BillingRequest(Long appointmentId, Long patientId, Long doctorId, BigDecimal consultationFee, BigDecimal additionalCharges) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.consultationFee = consultationFee;
        this.additionalCharges = additionalCharges;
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

    public static BillingRequestBuilder builder() {
        return new BillingRequestBuilder();
    }

    public static class BillingRequestBuilder {
        private Long appointmentId;
        private Long patientId;
        private Long doctorId;
        private BigDecimal consultationFee;
        private BigDecimal additionalCharges;

        public BillingRequestBuilder appointmentId(Long appointmentId) {
            this.appointmentId = appointmentId;
            return this;
        }

        public BillingRequestBuilder patientId(Long patientId) {
            this.patientId = patientId;
            return this;
        }

        public BillingRequestBuilder doctorId(Long doctorId) {
            this.doctorId = doctorId;
            return this;
        }

        public BillingRequestBuilder consultationFee(BigDecimal consultationFee) {
            this.consultationFee = consultationFee;
            return this;
        }

        public BillingRequestBuilder additionalCharges(BigDecimal additionalCharges) {
            this.additionalCharges = additionalCharges;
            return this;
        }

        public BillingRequest build() {
            return new BillingRequest(appointmentId, patientId, doctorId, consultationFee, additionalCharges);
        }
    }
}
