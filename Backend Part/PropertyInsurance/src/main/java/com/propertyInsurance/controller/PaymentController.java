package com.propertyInsurance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.propertyInsurance.dto.PaymentDto;
import com.propertyInsurance.serviceInterface.PaymentInterface;

@RestController
@RequestMapping("/api/Payment")
public class PaymentController {
	
	@Autowired
	private PaymentInterface paymentInterface;
	
	@GetMapping("/getAllPayment")
	public ResponseEntity<List<PaymentDto>> getAllPayment(){
		
		return paymentInterface.getAllPayment();
	}
	
	@GetMapping("/getById/{id}")
	public ResponseEntity<PaymentDto> getById(@PathVariable long id){
		
		return paymentInterface.getById(id);
	}
	
	@PostMapping("/createPayment")
	public ResponseEntity<String> createPayment(@RequestBody PaymentDto paymentDto){
		
		return paymentInterface.createPayment(paymentDto);
	}
}
