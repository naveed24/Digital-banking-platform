package com.bank.transaction_service.dto;

import java.math.BigDecimal;
import java.util.List;

public class AccountStatementResponse {

	private String accountNumber;
	
	private BigDecimal currentBalance;
	
	private List<TransactionResponse> transactions;

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public BigDecimal getCurrentBalance() {
		return currentBalance;
	}

	public void setCurrentBalance(BigDecimal currentBalance) {
		this.currentBalance = currentBalance;
	}

	public List<TransactionResponse> getTransactions() {
		return transactions;
	}

	public void setTransactions(List<TransactionResponse> transactions) {
		this.transactions = transactions;
	}
	
	
}
