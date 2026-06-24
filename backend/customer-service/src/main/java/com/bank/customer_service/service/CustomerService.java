package com.bank.customer_service.service;

import java.util.List;

import com.bank.customer_service.dto.CreateCustomerRequest;
import com.bank.customer_service.dto.CreateCustomerResponse;
import com.bank.customer_service.dto.CustomerResponse;
import com.bank.customer_service.dto.UpdateCustomerRequest;
import com.bank.customer_service.dto.UpdateKycRequest;

public interface CustomerService {
	
	CreateCustomerResponse createCustomer(CreateCustomerRequest request);
    
	CustomerResponse getCustomerById(Long id);
	
	CustomerResponse getCustomerByUserId(Long userId);
	
	CustomerResponse updateCustomer(Long id, UpdateCustomerRequest request);
	
	CustomerResponse updateKycStatus(Long id, UpdateKycRequest request);
	
	List<CustomerResponse> getAllCustomers();
	
	void deleteCustomer(Long id);
	
	CustomerResponse getCustomerByPhoneNumber(String phoneNumber);
}
