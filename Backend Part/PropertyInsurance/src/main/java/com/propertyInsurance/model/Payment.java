package com.propertyInsurance.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Payment {

	public Payment() {
		super();
	}
	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@Column
	private String customerId;
	@Column
	private String paymentId;
	@Column
	private String premium;
	@Column
	private String year;
		
	public Payment(long id, String customerId, String paymentId, String premium, String year) {
		super();
		this.id = id;
		this.customerId = customerId;
		this.paymentId = paymentId;
		this.premium = premium;
		this.year = year;
	}
		
	public long getId() {
		return id;
	} 
	public void setId(long id) {
		this.id = id;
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
