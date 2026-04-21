package com.propertyInsurance.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.propertyInsurance.model.Payment;

@Repository
public interface PaymentRepo extends JpaRepository<Payment, Long> {

	Optional<Payment> findByCustomerId(String customerId);

	Optional<Payment> findByCustomerIdAndPaymentId(String customerId, String paymentId);

}
