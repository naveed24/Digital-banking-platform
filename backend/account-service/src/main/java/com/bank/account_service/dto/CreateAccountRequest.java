package com.bank.account_service.dto;

import com.bank.account_service.entity.AccountType;

public class CreateAccountRequest {
	
	private Long customerId;
	
	private AccountType accountType;

	public Long getCustomerId() {
		return customerId;
	}

	public void setCustomerId(Long customerId) {
		this.customerId = customerId;
	}

	public AccountType getAccountType() {
		return accountType;
	}

	public void setAccountType(AccountType accountType) {
		this.accountType = accountType;
	}
	
	

}
