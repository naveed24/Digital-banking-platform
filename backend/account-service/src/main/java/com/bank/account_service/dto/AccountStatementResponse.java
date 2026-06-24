package com.bank.account_service.dto;

import java.math.BigDecimal;
import java.util.List;

import lombok.Data;

@Data
public class AccountStatementResponse {
	
	private String accountNumber;
	
	private BigDecimal currentBalance;
	
	private List<TransactionResponse> transactions;

}
