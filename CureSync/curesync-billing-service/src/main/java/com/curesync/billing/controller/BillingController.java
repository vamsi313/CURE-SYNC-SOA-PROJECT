package com.curesync.billing.controller;

import com.curesync.billing.dto.BillingDto;
import com.curesync.billing.dto.CreateBillingRequest;
import com.curesync.billing.entity.PaymentStatus;
import com.curesync.billing.service.BillingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/billings")
@Tag(name = "Billing Controller", description = "Endpoints for managing invoices, consultation fees, and payment status")
public class BillingController {

    @Autowired
    private BillingService billingService;

    @PostMapping
    @Operation(summary = "Generate a new billing invoice")
    public ResponseEntity<BillingDto> createBilling(@Valid @RequestBody CreateBillingRequest request) {
        BillingDto created = billingService.createBilling(request);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Get all billing invoices")
    public ResponseEntity<List<BillingDto>> getAllBillings() {
        return ResponseEntity.ok(billingService.getAllBillings());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get billing invoice by ID")
    public ResponseEntity<BillingDto> getBillingById(@PathVariable Long id) {
        return ResponseEntity.ok(billingService.getBillingById(id));
    }

    @GetMapping("/appointment/{appointmentId}")
    @Operation(summary = "Get billing invoice for appointment ID")
    public ResponseEntity<BillingDto> getBillingByAppointmentId(@PathVariable Long appointmentId) {
        return ResponseEntity.ok(billingService.getBillingByAppointmentId(appointmentId));
    }

    @GetMapping("/patient/{patientId}")
    @Operation(summary = "Get billing invoices for patient ID")
    public ResponseEntity<List<BillingDto>> getBillingsByPatientId(@PathVariable Long patientId) {
        return ResponseEntity.ok(billingService.getBillingsByPatientId(patientId));
    }

    @PostMapping("/{id}/pay")
    @Operation(summary = "Process payment for billing invoice")
    public ResponseEntity<BillingDto> payBilling(
            @PathVariable Long id,
            @RequestBody(required = false) java.util.Map<String, String> body) {
        return ResponseEntity.ok(billingService.updatePaymentStatus(id, PaymentStatus.PAID));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update payment status (PENDING, PAID, FAILED)")
    public ResponseEntity<BillingDto> updatePaymentStatus(
            @PathVariable Long id,
            @RequestParam PaymentStatus status) {
        return ResponseEntity.ok(billingService.updatePaymentStatus(id, status));
    }
}
