package com.propertyInsurance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
//import jakarta.validation.constraints.Size;

public class StructureDto {
	
public StructureDto() {
		
	}
	
	private Long id;
	
	@NotBlank(message = "Market Value cannot be blank")
	@Pattern(regexp = "/^[1-9][0-9]{5,8}$/", message = "Market Value cannot be 0")
	private String marketValue;
	
	@NotBlank(message = "Carpet Area cannot be blank")
	@Pattern(regexp = "/^[1-9][0-9]{2,4}$/", message = "Carpet Area cannot be 0")
	private String squareFeet;
	
	@NotBlank(message="Pincode cannot be blank")
	@Pattern(regexp = "/^[1-9]{1}[0-9]{5}$/", message="Pincode cannot be 0 and should be exactly 6 digits")
	private String pinCode;
	
	@NotBlank(message="Buildin age cannot be blank")
	private String buildingAge;
	
	@NotBlank(message="Floods effected cannot be 0")
	private String effected;
	
	@NotBlank(message="Security cannot be blank")
	private String security;
	
	@NotBlank(message="Person cannot be blank")
	private String person;
	
	@NotBlank(message="Customer Id cannot be blank")
	private String customerId;
	
	@NotBlank(message="Payment Id cannot be blank")
	private String paymentId;
	
	public StructureDto(Long id, String marketValue, String squareFeet, String pinCode, String buildingAge,
			String effected, String security, String person, String customerId, String paymentId) {
		super();
		this.id = id;
		this.marketValue = marketValue;
		this.squareFeet = squareFeet;
		this.pinCode = pinCode;
		this.buildingAge = buildingAge;
		this.effected = effected;
		this.security = security;
		this.person = person;
		this.customerId = customerId;
		this.paymentId = paymentId;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getMarketValue() {
		return marketValue;
	}
	public void setMarketValue(String marketValue) {
		this.marketValue = marketValue;
	}
	public String getSquareFeet() {
		return squareFeet;
	}
	public void setSquareFeet(String squareFeet) {
		this.squareFeet = squareFeet;
	}
	public String getPinCode() {
		return pinCode;
	}
	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}
	public String getBuildingAge() {
		return buildingAge;
	}
	public void setBuildingAge(String buildingAge) {
		this.buildingAge = buildingAge;
	}
	public String getEffected() {
		return effected;
	}
	public void setEffected(String effected) {
		this.effected = effected;
	}
	public String getSecurity() {
		return security;
	}
	public void setSecurity(String security) {
		this.security = security;
	}
	public String getPerson() {
		return person;
	}
	public void setPerson(String person) {
		this.person = person;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getPaymentId() {
		return paymentId;
	}
	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}
	
}
