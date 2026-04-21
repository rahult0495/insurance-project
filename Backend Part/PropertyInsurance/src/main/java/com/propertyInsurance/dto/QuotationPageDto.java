package com.propertyInsurance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class QuotationPageDto {
		
		
		private Long id;
		
		@NotBlank(message = "Market Value cannot be blank")
		@Pattern(regexp = "/^[1-9][0-9]{5,8}$/", message = "Market Value cannot be 0")
		@Size(min=100000, max=100000000, message="Min Market Value can be 10L and Max Market Value can be 10Cr")
		private String marketValue;
		
		@NotBlank(message = "Carpet Area cannot be blank")
		@Pattern(regexp = "/^[1-9][0-9]{2,4}$/", message = "Carpet Area cannot be 0")
		@Size(min = 100, max = 10000, message="Min and Max Carpet area can be 100sft and 10000sft respectively")
		private String squareFeet;
		
		@NotBlank(message="Pincode cannot be blank")
		@Pattern(regexp = "/^[1-9]{1}[0-9]{5}$/", message="Pincode cannot be 0 and should be exactly 6 digits")
		private String pinCode;
		
		@NotBlank(message="Year should be mentioned")
		private String year;
		
		@NotBlank(message="Premium cannot be blank")
		private String premium;
		
		public QuotationPageDto(Long id, String marketValue, String squareFeet, String pinCode, String year, String premium) {
			super();
			this.id = id;
			this.marketValue = marketValue;
			this.squareFeet = squareFeet;
			this.pinCode = pinCode;
			this.year = year;
			this.premium = premium;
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

		public String getYear() {
			return year;
		}

		public void setYear(String year) {
			this.year = year;
		}

		public String getPremium() {
			return premium;
		}

		public void setPremium(String premium) {
			this.premium = premium;
		}
		
		
		
		
	}

