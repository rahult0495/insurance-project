package com.propertyInsurance.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.propertyInsurance.model.CustomerSignUp;

@Repository
public interface CustomerSignUpPageRepo extends JpaRepository<CustomerSignUp, Long>{

	Optional<CustomerSignUp> findByMobileNoOrEmail(String mobileNo, String email);

	Optional<CustomerSignUp> findByMobileNo(String mobileNo);

	Optional<CustomerSignUp> findByEmail(String email);

	Optional<CustomerSignUp> findByMobileNo(Optional<CustomerSignUp> mobileNo);

}
