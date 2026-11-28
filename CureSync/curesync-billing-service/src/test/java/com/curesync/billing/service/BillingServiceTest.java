package com.curesync.billing.service;

import com.curesync.billing.client.NotificationClient;
import com.curesync.billing.dto.BillingDto;
import com.curesync.billing.dto.CreateBillingRequest;
import com.curesync.billing.entity.Billing;
import com.curesync.billing.entity.PaymentStatus;
import com.curesync.billing.exception.ResourceNotFoundException;
import com.curesync.billing.repository.BillingRepository;
import com.curesync.billing.service.impl.BillingServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit & Integration Tests for BillingService (Positive & Negative Test Cases)
 */
@ExtendWith(MockitoExtension.class)
class BillingServiceTest {

    @Mock
    private BillingRepository billingRepository;

    @Mock
    private NotificationClient notificationClient;

    @InjectMocks
    private BillingServiceImpl billingService;

    private CreateBillingRequest createRequest;
    private Billing billing;

    @BeforeEach
    void setUp() {
        createRequest = CreateBillingRequest.builder()
                .appointmentId(10L)
                .patientId(1L)
                .doctorId(2L)
                .consultationFee(new BigDecimal("150.00"))
                .additionalCharges(new BigDecimal("20.00"))
                .build();

        billing = Billing.builder()
                .id(100L)
                .appointmentId(10L)
                .patientId(1L)
                .doctorId(2L)
                .consultationFee(new BigDecimal("150.00"))
                .additionalCharges(new BigDecimal("20.00"))
                .totalAmount(new BigDecimal("170.00"))
                .paymentStatus(PaymentStatus.PENDING)
                .generatedDate(LocalDateTime.now())
                .build();
    }

    // 1. POSITIVE TEST: Create invoice with calculated total amount
    @Test
    void createBilling_Success_PositiveTest() {
        when(billingRepository.save(any(Billing.class))).thenReturn(billing);

        BillingDto result = billingService.createBilling(createRequest);

        assertNotNull(result);
        assertEquals(100L, result.getId());
        assertEquals(new BigDecimal("170.00"), result.getTotalAmount());
        assertEquals(PaymentStatus.PENDING, result.getPaymentStatus());
    }

    // 2. POSITIVE TEST: Payment marked as PAID triggers email notification to patient
    @Test
    void updatePaymentStatus_ToPaid_PositiveTest() {
        when(billingRepository.findById(100L)).thenReturn(Optional.of(billing));
        when(billingRepository.save(any(Billing.class))).thenReturn(billing);

        BillingDto result = billingService.updatePaymentStatus(100L, PaymentStatus.PAID);

        assertNotNull(result);
        // Verify notification service client was called
        verify(notificationClient, times(1)).sendNotification(any());
    }

    // 3. NEGATIVE TEST: Non-existent billing ID throws ResourceNotFoundException
    @Test
    void getBillingById_NotFound_NegativeTest() {
        when(billingRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> billingService.getBillingById(999L));
    }
}
