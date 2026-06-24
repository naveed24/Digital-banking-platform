package com.bank.account_service.feign;

import java.math.BigDecimal;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import com.bank.account_service.dto.TransactionRequest;
import com.bank.account_service.dto.TransferTransactionRequest;
import com.bank.account_service.service.TransactionType;


@FeignClient(name="transaction-service")
public interface TransactionClient {

	@PostMapping("/api/transactions")
	void createTransaction(@RequestParam String accountNumber, @RequestParam TransactionType transactionType, @RequestParam BigDecimal amount);
	
	@PostMapping("/api/transactions/deposit")
	void deposit(@RequestHeader("Authorization") String authHeader,@RequestBody TransactionRequest request);
	
	@PostMapping("/api/transactions/withdraw")
	void withdraw(
	        @RequestHeader("Authorization") String authHeader,
	        @RequestBody TransactionRequest request);
	
	@PostMapping("/api/transactions/transfer")
	void transfer(
	        @RequestHeader("Authorization") String authHeader,
	        @RequestBody TransferTransactionRequest request);
	
}
