package com.propertyInsurance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.propertyInsurance.model.QuotationPage;

@Repository
public interface QuotationPageRepo extends JpaRepository<QuotationPage, Long>{

}
