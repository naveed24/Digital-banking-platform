package com.bank.customer_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.customer_service.dto.CreateCustomerRequest;
import com.bank.customer_service.dto.CreateCustomerResponse;
import com.bank.customer_service.dto.CustomerResponse;
import com.bank.customer_service.dto.UpdateCustomerRequest;
import com.bank.customer_service.dto.UpdateKycRequest;
import com.bank.customer_service.service.CustomerService;


@RestController
@RequestMapping("/api/customers")
public class CustomerController {
	
	private final CustomerService customerService;

	public CustomerController(CustomerService customerService) {
		this.customerService = customerService;
	}
	
	
	@PostMapping
	public CreateCustomerResponse createCustomer(@RequestBody CreateCustomerRequest request) {
		return customerService.createCustomer(request);
	}
	
	@GetMapping("/{id}")
	public CustomerResponse getCustomerById(@PathVariable Long id) {
		
		return customerService.getCustomerById(id);
	}
	
	
	@GetMapping("/user/{userId}")
	public CustomerResponse getCustomerByUserId(@PathVariable Long userId) {
		
		return customerService.getCustomerByUserId(userId);
	}
	
	@PutMapping("/{id}")
	public CustomerResponse updateCustomer(@PathVariable Long id,@RequestBody UpdateCustomerRequest request) {
		return customerService.updateCustomer(id, request);
	}
	
	@PatchMapping("{id}/kyc")
	public CustomerResponse updateKycStatus(@PathVariable Long id, @RequestBody UpdateKycRequest request) {
		return customerService.updateKycStatus(id, request);
	}
	
	
	@GetMapping
	public List<CustomerResponse> getAllCustomers(){
		
		return customerService.getAllCustomers();
	}
	
	@DeleteMapping("/{id}")
	public String deleteCustomer(@PathVariable Long id) {
		customerService.deleteCustomer(id);
		return "Customer deleted successfully";
	}
	
	public CustomerResponse getCustomerByPhoneNumber(@PathVariable String phoneNumber) {
		
		return customerService.getCustomerByPhoneNumber(phoneNumber);
	}
	

}
