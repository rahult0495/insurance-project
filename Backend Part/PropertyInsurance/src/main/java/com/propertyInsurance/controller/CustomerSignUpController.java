package com.propertyInsurance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.propertyInsurance.dto.CustomerSignUpDto;
import com.propertyInsurance.serviceInterface.CustomerSignUpInterface;

@RestController
@RequestMapping("/api/CustomerSignUp")
@CrossOrigin(origins="*")
public class CustomerSignUpController {

	@Autowired
	private CustomerSignUpInterface customerSignUpInterface;
	
	@GetMapping("/getAllCustomers")
	public ResponseEntity<List<CustomerSignUpDto>> getAllCustomers(){
		return customerSignUpInterface.getAllCustomers();
	}
	
	@GetMapping("/getById/{id}")
	public ResponseEntity<CustomerSignUpDto> getById(@PathVariable long id){
		return customerSignUpInterface.getById(id);
		
	}
	
	@PostMapping("/addCustomer")
	public ResponseEntity<String> addCustomer(@RequestBody CustomerSignUpDto signUpDto){
		System.out.println(signUpDto.getEmail() +" "+ signUpDto.getMobileNo());
		return customerSignUpInterface.addCustomer(signUpDto);
	}
	
	
	@DeleteMapping("/deleteById/{id}")
	public ResponseEntity<String> deleteById(@PathVariable long id){
		return customerSignUpInterface.deleteById(id);
	}
	
	@PutMapping("/updateDetails/{id}")
	ResponseEntity<String> updateDetails(@PathVariable long id, @RequestBody CustomerSignUpDto signUpDto){
		return customerSignUpInterface.updateDetails(id, signUpDto);
	}
	
	@GetMapping("/checkMobileNumber")
	public ResponseEntity<Boolean> checkMobileNumber(@RequestParam @PathVariable String mobileNo){
		
		return customerSignUpInterface.checkMobileNumber(mobileNo);
	
	}
}
