package com.bank.customer_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bank.customer_service.dto.CreateCustomerRequest;
import com.bank.customer_service.dto.CreateCustomerResponse;
import com.bank.customer_service.dto.CustomerResponse;
import com.bank.customer_service.dto.UpdateCustomerRequest;
import com.bank.customer_service.dto.UpdateKycRequest;
import com.bank.customer_service.entity.Customer;
import com.bank.customer_service.entity.KycStatus;
import com.bank.customer_service.exception.CustomerNotFoundException;
import com.bank.customer_service.repository.CustomerRepository;


@Service
public class CustomerServiceImpl implements CustomerService{

	
	private final CustomerRepository customerRepository;
	
	

	public CustomerServiceImpl(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}
	

	@Override
	public CreateCustomerResponse createCustomer(CreateCustomerRequest request) {
		// TODO Auto-generated method stub
		Customer customer= new Customer();
		customer.setUserId(request.getUserId());
		customer.setFirstName(
                request.getFirstName());

        customer.setLastName(
                request.getLastName());

        customer.setPhoneNumber(
                request.getPhoneNumber());

        customer.setDateOfBirth(
                request.getDateOfBirth());

        customer.setAddress(
                request.getAddress());

        customer.setKycStatus(
                KycStatus.PENDING);
        
        customerRepository.save(customer);
        
		return new CreateCustomerResponse("Customer Created Successfully");
	}


	@Override
	public CustomerResponse getCustomerById(Long id) {
		// TODO Auto-generated method stub
		Customer customer=customerRepository
				                  .findById(id)
				                  .orElseThrow(() ->
				                           new CustomerNotFoundException("Customer not found"));
		return mapToResponse(customer);
	}


	@Override
	public CustomerResponse getCustomerByUserId(Long userId) {
		// TODO Auto-generated method stub
		Customer customer=customerRepository
				               .findByUserId(userId)
				               .orElseThrow(() ->
				                   new CustomerNotFoundException("Cusotmer not found"));
		return mapToResponse(customer);
	}
	
	private CustomerResponse mapToResponse(Customer customer) {
		
		CustomerResponse response=new CustomerResponse();
		
		response.setId(customer.getId());
		
		response.setUserId(customer.getUserId());
		
		response.setFirstName(customer.getFirstName());
		
		response.setLastName(customer.getLastName());
		
		response.setPhoneNumber(customer.getPhoneNumber());
		
		response.setDateOfBirth(customer.getDateOfBirth());
		
		response.setAddress(customer.getAddress());
		
		response.setKycStatus(customer.getKycStatus().name());
		
		return response;
	}


	@Override
	public CustomerResponse updateCustomer(Long id, UpdateCustomerRequest request) {
		// TODO Auto-generated method stub
		Customer customer=customerRepository.findById(id)
				                           .orElseThrow(() ->
				                               new CustomerNotFoundException("Customer not found"));
		customer.setPhoneNumber(request.getPhoneNumber());
		 customer.setDateOfBirth(
		            request.getDateOfBirth());

		    customer.setAddress(
		            request.getAddress());

		    customerRepository.save(customer);
		return mapToResponse(customer);
	}


	@Override
	public CustomerResponse updateKycStatus(Long id, UpdateKycRequest request) {
		// TODO Auto-generated method stub
		Customer customer= customerRepository
				                 .findById(id)
				                 .orElseThrow(() ->
				                      new CustomerNotFoundException("Customer not found"));
		
		customer.setKycStatus(request.getKycStatus());
		
		customerRepository.save(customer);
		
		return mapToResponse(customer);
	}


	@Override
	public List<CustomerResponse> getAllCustomers() {
		// TODO Auto-generated method stub
		return customerRepository.findAll()
				     .stream()
				     .map(this::mapToResponse)
				     .toList();
	}


	@Override
	public void deleteCustomer(Long id) {
		// TODO Auto-generated method stub
		
		Customer customer= customerRepository.findById(id)
				                       .orElseThrow(() ->
				                          new CustomerNotFoundException("Customer not found"));
		
		customerRepository.delete(customer);
		
	}


	@Override
	public CustomerResponse getCustomerByPhoneNumber(String phoneNumber) {
		// TODO Auto-generated method stub
		Customer customer=customerRepository
	               .findByPhoneNumber(phoneNumber)
	               .orElseThrow(() ->
	                   new CustomerNotFoundException("Cusotmer not found"));
              return mapToResponse(customer);
	}
	
	

	
}
