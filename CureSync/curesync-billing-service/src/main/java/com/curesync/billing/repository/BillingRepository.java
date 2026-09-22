package com.curesync.billing.repository;

import com.curesync.billing.entity.Billing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BillingRepository extends JpaRepository<Billing, Long> {
    Optional<Billing> findByAppointmentId(Long appointmentId);
    List<Billing> findByPatientId(Long patientId);
    List<Billing> findByDoctorId(Long doctorId);
}
