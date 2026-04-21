package com.propertyInsurance.serviceInterface;

import java.util.List;

import org.springframework.http.ResponseEntity;
import com.propertyInsurance.dto.StructureDto;



public interface StructureInterface {
	ResponseEntity<List<StructureDto>> getAllStruct();
	ResponseEntity<StructureDto> getById(long id);
	ResponseEntity<String> createCustomer(StructureDto structDto);
	ResponseEntity<String> deleteById(long id);
	ResponseEntity<String> updateDetails(Long id, StructureDto structDto);
	
}
