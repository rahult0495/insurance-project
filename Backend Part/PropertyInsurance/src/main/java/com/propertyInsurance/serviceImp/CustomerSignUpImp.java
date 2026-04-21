package com.propertyInsurance.serviceImp;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.propertyInsurance.dto.CustomerSignUpDto;
import com.propertyInsurance.exceptions.DuplicateValueFoundException;
import com.propertyInsurance.exceptions.RecordNotFoundException;
import com.propertyInsurance.model.CustomerSignUp;
import com.propertyInsurance.repository.CustomerSignUpPageRepo;
import com.propertyInsurance.serviceInterface.CustomerSignUpInterface;

@Service
public class CustomerSignUpImp implements CustomerSignUpInterface{
	
	@Autowired
	private CustomerSignUpPageRepo customerSignUpRepo;
	
	@Autowired
	private ModelMapper modelMapper;
	

	public ResponseEntity<List<CustomerSignUpDto>> getAllCustomers() {
		
		List<CustomerSignUp> signUpData = customerSignUpRepo.findAll();
		
		if(signUpData.isEmpty()){
			throw new RecordNotFoundException("Customer not found");
		}
		
		List<CustomerSignUpDto> signUpInfo = signUpData.stream().map(customer ->modelMapper.map(customer, CustomerSignUpDto.class)).collect(Collectors.toList());
		return ResponseEntity.status(HttpStatus.OK).body(signUpInfo);
	}

	
	public ResponseEntity<CustomerSignUpDto> getById(long id) {
		
		Optional<CustomerSignUp> signUpId =customerSignUpRepo.findById(id);
		
		if(signUpId.isEmpty()) {
			throw new RecordNotFoundException("Customer not found");
		}
		
		CustomerSignUpDto signUpDto = modelMapper.map(signUpId,CustomerSignUpDto.class);
		
		return ResponseEntity.status(HttpStatus.OK).body(signUpDto);
	}

	public ResponseEntity<String> addCustomer(CustomerSignUpDto signUpDto) {
		
		String mobileNo = signUpDto.getMobileNo();
		String email = signUpDto.getEmail();
		
		
		Optional<CustomerSignUp> signUpDetails = customerSignUpRepo.findByMobileNoOrEmail(mobileNo, email);
		
		if(signUpDetails.isPresent()) {
			throw new DuplicateValueFoundException("Email or mobile no is already used");
		}
		
		CustomerSignUp signUpData = modelMapper.map(signUpDto, CustomerSignUp.class);
		customerSignUpRepo.save(signUpData);
		
		return ResponseEntity.status(HttpStatus.CREATED).body("Customer Sign Up Successful!");
		
	}


	
	public ResponseEntity<String> deleteById(long id) {
		
		Optional<CustomerSignUp> signUpId = customerSignUpRepo.findById(id);
		
		if(signUpId.isEmpty()) {
			throw new RecordNotFoundException("Data Not Found");
		}
		
		customerSignUpRepo.deleteById(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Customer Deleted");
	}


	public ResponseEntity<String> updateDetails(long id, CustomerSignUpDto signUpDto) {
		
		Optional<CustomerSignUp> signUpId = customerSignUpRepo.findById(id);
		
		if(signUpId.isEmpty()) {
			throw new RecordNotFoundException("Customer Not Found");
		}
		
		CustomerSignUp existingDetails = signUpId.get();
		

		Optional<CustomerSignUp> sameMobileNo = customerSignUpRepo.findByMobileNo(signUpDto.getMobileNo());
		if(sameMobileNo.isPresent() && sameMobileNo.get().getId() != id) {
			throw new DuplicateValueFoundException("Mobile number already exists");
		}
		
		Optional<CustomerSignUp> sameEmail = customerSignUpRepo.findByEmail(signUpDto.getEmail());
		if(sameEmail.isPresent() && sameEmail.get().getId() != id) {
			throw new DuplicateValueFoundException("Email already exists");
		}
		
		
		
		existingDetails.setName(signUpDto.getName());
		existingDetails.setEmail(signUpDto.getEmail());
		existingDetails.setMobileNo(signUpDto.getMobileNo());
		
		customerSignUpRepo.save(existingDetails);
		
		
		return ResponseEntity.status(HttpStatus.OK).body("Details Updated");
	}


	@Override
	public ResponseEntity<Boolean> checkMobileNumber(String mobileNo) {
		Optional<CustomerSignUp> mobileExists = customerSignUpRepo.findByMobileNo(mobileNo);
		
		if(mobileExists.isEmpty()) {
			throw new RecordNotFoundException("Mobile Number not registered");
		}
		
		
		return ResponseEntity.status(HttpStatus.OK).body(true);
	}
	
}
