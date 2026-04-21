package com.propertyInsurance.serviceInterface;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.propertyInsurance.dto.PaymentDto;

public interface PaymentInterface {
	
	ResponseEntity<List<PaymentDto>> getAllPayment();
	ResponseEntity<PaymentDto> getById(long id);
	ResponseEntity<String> createPayment(PaymentDto paymentDto);

}
