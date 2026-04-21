package com.propertyInsurance.dto;

import jakarta.validation.constraints.NotBlank;

public class CustomerSignUpDto {

	@NotBlank
	private Long id;

	@NotBlank(message = "Name cannot be blank")
	private String name;

	@NotBlank(message = "Mobile number cannot be blank")
	private String mobileNo;

	@NotBlank(message = "Email cannot be blank")
	private String email;

	@NotBlank(message = "Customer Id cannot be blank")
	private String customerId;

	public CustomerSignUpDto(Long id, String name, String mobileNo, String email, String customerId, String paymentId) {
		super();
		this.id = id;
		this.name = name;
		this.mobileNo = mobileNo;
		this.email = email;
		this.customerId = customerId;
	}
	
	public CustomerSignUpDto()
	{
		super();
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

}
