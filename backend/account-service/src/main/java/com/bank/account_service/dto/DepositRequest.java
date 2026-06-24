package com.bank.account_service.dto;

import java.math.BigDecimal;

public class DepositRequest {
	
	private BigDecimal amount;

	public DepositRequest(BigDecimal amount) {
		this.amount = amount;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	
	
	

}
