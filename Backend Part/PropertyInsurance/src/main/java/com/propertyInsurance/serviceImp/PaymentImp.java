package com.propertyInsurance.serviceImp;


import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.propertyInsurance.dto.PaymentDto;
import com.propertyInsurance.exceptions.DuplicateValueFoundException;
import com.propertyInsurance.exceptions.RecordNotFoundException;
import com.propertyInsurance.model.Payment;
import com.propertyInsurance.repository.PaymentRepo;
import com.propertyInsurance.serviceInterface.PaymentInterface;

@Service
public class PaymentImp implements PaymentInterface{
	
	@Autowired
	public PaymentRepo paymentRepo;
	
	@Autowired
	public ModelMapper modelMapper;
	
	public ResponseEntity<List<PaymentDto>> getAllPayment() {
		
		List<Payment> data = paymentRepo.findAll();
		
		if(data.isEmpty()) {
			throw new RecordNotFoundException("Payment information is not available");
		}
		
		List<PaymentDto> paymentInfo = data.stream().map(pay -> modelMapper.map(pay,PaymentDto.class)).collect(Collectors.toList());
		
		return ResponseEntity.status(HttpStatus.OK).body(paymentInfo);
	}

	
	public ResponseEntity<PaymentDto> getById(long id) {
		Optional<Payment> payId = paymentRepo.findById(id);
		
		if(payId.isEmpty()) {
			throw new RecordNotFoundException("Payment Id is not found");
		}
		
		PaymentDto paymentDto = modelMapper.map(payId, PaymentDto.class);
		
		return ResponseEntity.status(HttpStatus.OK).body(paymentDto);
	}


	public ResponseEntity<String> createPayment(PaymentDto paymentDto) {
		
		String customerId = paymentDto.getCustomerId();
		String paymentId = paymentDto.getPaymentId();
		
		Optional<Payment> existingPayment = paymentRepo.findByCustomerIdAndPaymentId(customerId, paymentId);
		
		if(existingPayment.isPresent()) {
			throw new DuplicateValueFoundException("Payment with same CustomerId and paymentId exists");
		}
		
		Payment payment = modelMapper.map(paymentDto, Payment.class);
		
		paymentRepo.save(payment);
		
		return ResponseEntity.status(HttpStatus.CREATED).body("Payment Created SUccessfully");
	}
	
	

}
