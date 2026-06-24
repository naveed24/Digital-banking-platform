package com.bank.transaction_service.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bank.account_service.dto.TransactionRequest;
import com.bank.transaction_service.dto.TransactionResponse;
import com.bank.transaction_service.dto.TransferTransactionRequest;
import com.bank.transaction_service.entity.TransactionType;
import com.bank.transaction_service.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

	private final TransactionService transactionService;

	public TransactionController(TransactionService transactionService) {
		this.transactionService = transactionService;
	}
	
	@PostMapping
	public TransactionResponse createTransaction(@RequestParam String accountNumber,@RequestParam TransactionType transactionType,@RequestParam BigDecimal amount) {
		return transactionService.createTransaction(accountNumber, transactionType, amount);
	}
	
	

	
	@GetMapping("/{accountNumber}/mini-statement")
	public List<TransactionResponse> getMiniStatement( @PathVariable String accountNumber){
		return transactionService.getMinStatement(accountNumber);
	}
	
	@GetMapping("/{accountNumber}")
	public List<TransactionResponse> getTransactionByAccountNumber(@PathVariable String accountNumber){
		
		return transactionService.getTransactionByAccount(accountNumber);
	}
	
	@PostMapping("/deposit")
	public ResponseEntity<?> deposit(
	        @RequestHeader("Authorization") String authHeader,
	        @RequestBody TransactionRequest request) {
		
		System.out.println("DEPOSIT HIT");

	    System.out.println(
	            "Auth Header in Transaction Service = "
	            + authHeader);
	    
	    transactionService.deposit(request);

	    return ResponseEntity.ok(
	            "Deposit transaction created successfully");
	}
	
	@PostMapping("/withdraw")
	public ResponseEntity<?> withdraw(
	        @RequestHeader("Authorization") String authHeader,
	        @RequestBody TransactionRequest request) {
		System.out.println("WITHDRAW HIT");

	    transactionService.withdraw(request);

	    return ResponseEntity.ok(
	            "Withdraw transaction created successfully");
	}
	
	
	@PostMapping("/transfer")
	public ResponseEntity<?> transfer(
	        @RequestHeader("Authorization") String authHeader,
	        @RequestBody TransferTransactionRequest request){

	    System.out.println("TRANSFER HIT");

	    transactionService.transfer(request);

	    return ResponseEntity.ok("Transferred Successfully");
	}
	
	
	
}
