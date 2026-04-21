package com.propertyInsurance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.propertyInsurance.dto.StructureDto;
import com.propertyInsurance.serviceInterface.StructureInterface;


@RestController
@RequestMapping("/api/Structure")
public class StructureController {
	
	@Autowired
	private StructureInterface structureInterface;
	

	// StructureInterface structureInterface;
	 
	 
	
	
	@GetMapping("/getAllStruct")
	public ResponseEntity<List<StructureDto>> getAllStruct(){
		
		return structureInterface.getAllStruct();
	}
	
	@GetMapping("/getById/{id}")
	public ResponseEntity<StructureDto> getById(@PathVariable long id){
		
		return structureInterface.getById(id);
		
	}
	
	@PostMapping("/createCustomer")
	public ResponseEntity<String> createCustomer(@RequestBody StructureDto structDto){
		return structureInterface.createCustomer(structDto);
	}
	
	
	@DeleteMapping("/deleteById/{id}")
	public ResponseEntity<String> deleteById(@PathVariable long id){
		
		return structureInterface.deleteById(id);
	}
	
	@PutMapping("/updateDetails/{id}")
	public ResponseEntity<String> updateDetails(@PathVariable long id, @RequestBody StructureDto structDto) {
		return structureInterface.updateDetails(id, structDto);
	}
}
