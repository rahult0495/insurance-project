package com.propertyInsurance.serviceInterface;

import java.util.List;


import org.springframework.http.ResponseEntity;

import com.propertyInsurance.dto.CustomerSignUpDto;


public interface CustomerSignUpInterface {
	
	ResponseEntity<List<CustomerSignUpDto>> getAllCustomers();
	ResponseEntity<CustomerSignUpDto> getById(long id);
	ResponseEntity<String> addCustomer(CustomerSignUpDto signUpDto);
	ResponseEntity<String> deleteById(long id);
	ResponseEntity<String> updateDetails(long id, CustomerSignUpDto signUpDto);
	ResponseEntity<Boolean> checkMobileNumber(String mobileNo);
}

