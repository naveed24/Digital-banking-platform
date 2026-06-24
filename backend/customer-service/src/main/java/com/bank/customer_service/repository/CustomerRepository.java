package com.bank.customer_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.customer_service.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer,Long>{
	Optional<Customer> findByUserId(Long userId);
	
	Optional<Customer> findByPhoneNumber(String phoneNumber);
}


