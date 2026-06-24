package com.bank.account_service.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TransactionResponse {

	private Long id;
	
	private String accountNumber;
	
	private String transactionType;
	
	private BigDecimal amount;
	
	private LocalDateTime transactionTime;
	
	
}
