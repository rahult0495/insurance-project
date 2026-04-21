package com.propertyInsurance.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.propertyInsurance.model.Structure;

@Repository
public interface StructureRepo extends JpaRepository<Structure, Long>{

	Optional<Structure> findByCustomerIdOrPaymentId(String customerId, String paymentId);

}
