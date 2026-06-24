package com.bank.customer_service.dto;

public class CreateCustomerResponse {
	private String message;

	public CreateCustomerResponse() {
		
	}
	public CreateCustomerResponse(String message) {

		this.message = message;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	
	

}
