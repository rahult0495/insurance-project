package com.propertyInsurance.serviceImp;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.propertyInsurance.dto.StructureDto;
import com.propertyInsurance.exceptions.DuplicateValueFoundException;
import com.propertyInsurance.exceptions.RecordNotFoundException;
import com.propertyInsurance.model.Structure;
import com.propertyInsurance.repository.StructureRepo;
import com.propertyInsurance.serviceInterface.StructureInterface;

@Service
public class StructureImp implements StructureInterface {
	
	@Autowired
	private StructureRepo structRepo;
	
	@Autowired
	private ModelMapper modelMapper;
	
	public ResponseEntity<List<StructureDto>> getAllStruct(){
		
		List<Structure> data = structRepo.findAll();
		
		if(data.isEmpty()) {
			throw new RecordNotFoundException("Data Not Found");
		}
		
		List<StructureDto> info = data.stream().map(struct ->modelMapper.map(struct, StructureDto.class)).collect(Collectors.toList());
		
		return ResponseEntity.status(HttpStatus.OK).body(info);	
	
	}
	
	public ResponseEntity<StructureDto> getById(long id){
		
		Optional<Structure> structId = structRepo.findById(id);
		
		if(structId.isEmpty()) {
			throw new RecordNotFoundException("Data not found");
		}
		
		StructureDto structDto = modelMapper.map(structId, StructureDto.class);
		
		return ResponseEntity.status(HttpStatus.OK).body(structDto);

	}


	public ResponseEntity<String> createCustomer(StructureDto structDto) {
		
		String customerId = structDto.getCustomerId();
		String paymentId = structDto.getPaymentId();
		
		Optional<Structure> structDetails = structRepo.findByCustomerIdOrPaymentId(customerId, paymentId);
		
	if(structDetails.isPresent()) {
		throw new DuplicateValueFoundException("Customer with same CustomerId or PaymentId exists");
	}
	
	Structure data = modelMapper.map(structDto, Structure.class);
	structRepo.save(data);
	
	return ResponseEntity.status(HttpStatus.CREATED).body("Customer created");
	
	}
	
	
	public ResponseEntity<String> deleteById(long id){
		
		Optional<Structure> structId =structRepo.findById(id);
		
		if(structId.isEmpty()) {
			throw new RecordNotFoundException("Data Not Found");
		}
		
		structRepo.deleteById(id);
		
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Customer Deleted");
			
	}

	
	public ResponseEntity<String> updateDetails(Long id, StructureDto structDto) {
		
		
		Optional<Structure> structData = structRepo.findById(id);
		
		if(structData.isEmpty()) {
			throw new RecordNotFoundException("Details not found with id: " + id);
		}
		
		Structure existingDetails = structData.get();
		
		existingDetails.setMarketValue(structDto.getMarketValue());
		existingDetails.setSquareFeet(structDto.getSquareFeet());
		existingDetails.setPinCode(structDto.getPinCode());
		existingDetails.setBuildingAge(structDto.getBuildingAge());
		existingDetails.setPerson(structDto.getPerson());
		existingDetails.setSecurity(structDto.getSecurity());
		
		structRepo.save(existingDetails);
		
		return ResponseEntity.status(HttpStatus.OK).body("Details Updated");
		
	}







}