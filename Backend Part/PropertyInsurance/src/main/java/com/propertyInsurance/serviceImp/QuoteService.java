package com.propertyInsurance.serviceImp;

import org.modelmapper.ModelMapper;

import com.propertyInsurance.dto.QuotationPageDto;
import com.propertyInsurance.model.QuotationPage;


public class QuoteService {
	
	private ModelMapper modelMapper;
	
	public QuotationPageDto convertToDto(QuotationPage quotationPage) {
		return modelMapper.map(quotationPage, QuotationPageDto.class);
	}
	
	public QuotationPage convertToEntity(QuotationPageDto quotationPageDto) {
		return modelMapper.map(quotationPageDto, QuotationPage.class);
	}

}
