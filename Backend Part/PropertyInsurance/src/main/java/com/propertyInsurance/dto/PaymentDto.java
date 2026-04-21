package com.propertyInsurance.dto;

import jakarta.validation.constraints.NotBlank;

public class PaymentDto {
	
	public PaymentDto() {
		super();
	}

	private long id;
	
	@NotBlank(message="Payment Id Cannot be blank")
	private String paymentId;
	@NotBlank(message="Customer Id cannot be blank")
	private String customerId;
	@NotBlank(message="Premium cannot be blank")
	private String premium;
	@NotBlank(message="Years cannot be blank")
	private String year;
	
	
	public PaymentDto(long id, @NotBlank(message = "Payment Id Cannot be blank") String paymentId,
			@NotBlank(message = "Customer Id cannot be blank") String customerId,
			@NotBlank(message = "Premium cannot be blank") String premium,
			@NotBlank(message = "Years cannot be blank") String year) {
		super();
		this.id = id;
		this.paymentId = paymentId;
		this.customerId = customerId;
		this.premium = premium;
		this.year = year;
	}


	public long getId() {
		return id;
	}


	public void setId(long id) {
		this.id = id;
	}


	public String getPaymentId() {
		return paymentId;
	}


	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}


	public String getCustomerId() {
		return customerId;
	}


	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}


	public String getPremium() {
		return premium;
	}


	public void setPremium(String premium) {
		this.premium = premium;
	}


	public String getYear() {
		return year;
	}


	public void setYear(String year) {
		this.year = year;
	}
	
	
	
}
