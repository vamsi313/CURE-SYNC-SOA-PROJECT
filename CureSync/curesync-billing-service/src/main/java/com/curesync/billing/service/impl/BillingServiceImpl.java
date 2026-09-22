package com.curesync.billing.service.impl;

import com.curesync.billing.client.NotificationClient;
import com.curesync.billing.dto.BillingDto;
import com.curesync.billing.dto.CreateBillingRequest;
import com.curesync.billing.dto.NotificationRequest;
import com.curesync.billing.entity.Billing;
import com.curesync.billing.entity.PaymentStatus;
import com.curesync.billing.exception.ResourceNotFoundException;
import com.curesync.billing.repository.BillingRepository;
import com.curesync.billing.service.BillingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BillingServiceImpl implements BillingService {

    @Autowired
    private BillingRepository billingRepository;

    @Autowired
    private NotificationClient notificationClient;

    @Override
    public BillingDto createBilling(CreateBillingRequest request) {
        BigDecimal additional = request.getAdditionalCharges() != null ? request.getAdditionalCharges() : BigDecimal.ZERO;
        BigDecimal total = request.getConsultationFee().add(additional);

        Billing billing = Billing.builder()
                .appointmentId(request.getAppointmentId())
                .patientId(request.getPatientId())
                .doctorId(request.getDoctorId())
                .consultationFee(request.getConsultationFee())
                .additionalCharges(additional)
                .totalAmount(total)
                .paymentStatus(PaymentStatus.PENDING)
                .build();

        Billing saved = billingRepository.save(billing);
        return mapToDto(saved);
    }

    @Override
    public BillingDto getBillingById(Long id) {
        Billing billing = billingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Billing invoice not found with ID: " + id));
        return mapToDto(billing);
    }

    @Override
    public BillingDto getBillingByAppointmentId(Long appointmentId) {
        Billing billing = billingRepository.findByAppointmentId(appointmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Billing invoice not found for appointment ID: " + appointmentId));
        return mapToDto(billing);
    }

    @Override
    public List<BillingDto> getBillingsByPatientId(Long patientId) {
        return billingRepository.findByPatientId(patientId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<BillingDto> getBillingsByDoctorId(Long doctorId) {
        return billingRepository.findByDoctorId(doctorId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<BillingDto> getAllBillings() {
        return billingRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public BillingDto updatePaymentStatus(Long id, PaymentStatus status) {
        Billing billing = billingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Billing invoice not found with ID: " + id));

        billing.setPaymentStatus(status);
        Billing updated = billingRepository.save(billing);

        if (status == PaymentStatus.PAID) {
            NotificationRequest notification = NotificationRequest.builder()
                    .recipient("patient_" + updated.getPatientId() + "@curesync.com")
                    .subject("Payment Receipt Confirmation - CureSync")
                    .message(String.format("Payment of $%s received for Invoice #%d (Appointment #%d). Thank you!",
                            updated.getTotalAmount(), updated.getId(), updated.getAppointmentId()))
                    .type("EMAIL")
                    .build();
            notificationClient.sendNotification(notification);
        }

        return mapToDto(updated);
    }

    private BillingDto mapToDto(Billing billing) {
        return BillingDto.builder()
                .id(billing.getId())
                .appointmentId(billing.getAppointmentId())
                .patientId(billing.getPatientId())
                .doctorId(billing.getDoctorId())
                .consultationFee(billing.getConsultationFee())
                .additionalCharges(billing.getAdditionalCharges())
                .totalAmount(billing.getTotalAmount())
                .paymentStatus(billing.getPaymentStatus())
                .generatedDate(billing.getGeneratedDate())
                .build();
    }
}
