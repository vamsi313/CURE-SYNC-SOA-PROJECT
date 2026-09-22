package com.curesync.billing.service;

import com.curesync.billing.dto.BillingDto;
import com.curesync.billing.dto.CreateBillingRequest;
import com.curesync.billing.entity.PaymentStatus;

import java.util.List;

public interface BillingService {
    BillingDto createBilling(CreateBillingRequest request);
    BillingDto getBillingById(Long id);
    BillingDto getBillingByAppointmentId(Long appointmentId);
    List<BillingDto> getBillingsByPatientId(Long patientId);
    List<BillingDto> getBillingsByDoctorId(Long doctorId);
    List<BillingDto> getAllBillings();
    BillingDto updatePaymentStatus(Long id, PaymentStatus status);
}
