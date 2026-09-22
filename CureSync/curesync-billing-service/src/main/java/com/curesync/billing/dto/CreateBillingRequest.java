package com.curesync.billing.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class CreateBillingRequest {

    @NotNull(message = "Appointment ID is required")
    private Long appointmentId;

    @NotNull(message = "Patient ID is required")
    private Long patientId;

    @NotNull(message = "Doctor ID is required")
    private Long doctorId;

    @NotNull(message = "Consultation fee is required")
    private BigDecimal consultationFee;

    private BigDecimal additionalCharges;

    public CreateBillingRequest() {
    }

    public CreateBillingRequest(Long appointmentId, Long patientId, Long doctorId, BigDecimal consultationFee, BigDecimal additionalCharges) {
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

    public static CreateBillingRequestBuilder builder() {
        return new CreateBillingRequestBuilder();
    }

    public static class CreateBillingRequestBuilder {
        private Long appointmentId;
        private Long patientId;
        private Long doctorId;
        private BigDecimal consultationFee;
        private BigDecimal additionalCharges;

        public CreateBillingRequestBuilder appointmentId(Long appointmentId) {
            this.appointmentId = appointmentId;
            return this;
        }

        public CreateBillingRequestBuilder patientId(Long patientId) {
            this.patientId = patientId;
            return this;
        }

        public CreateBillingRequestBuilder doctorId(Long doctorId) {
            this.doctorId = doctorId;
            return this;
        }

        public CreateBillingRequestBuilder consultationFee(BigDecimal consultationFee) {
            this.consultationFee = consultationFee;
            return this;
        }

        public CreateBillingRequestBuilder additionalCharges(BigDecimal additionalCharges) {
            this.additionalCharges = additionalCharges;
            return this;
        }

        public CreateBillingRequest build() {
            return new CreateBillingRequest(appointmentId, patientId, doctorId, consultationFee, additionalCharges);
        }
    }
}
