package com.bank.account_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.account_service.dto.AccountResponse;
import com.bank.account_service.dto.CreateAccountRequest;
import com.bank.account_service.dto.DepositRequest;
import com.bank.account_service.dto.TransactionRequest;
import com.bank.account_service.dto.TransferRequest;
import com.bank.account_service.dto.TransferTransactionRequest;
import com.bank.account_service.dto.WithdrawRequest;
import com.bank.account_service.feign.TransactionClient;
import com.bank.account_service.service.AccountService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
	
	private final AccountService accountService;
	
	private final TransactionClient transactionClient;

	public AccountController(AccountService accountService, TransactionClient transactionClient) {
		this.accountService = accountService;
		this.transactionClient = transactionClient;
	}
	
	@PostMapping
	public AccountResponse createAccount(@RequestBody CreateAccountRequest request) {
		
		return accountService.createAccount(request);
	}
	
	@GetMapping("/{accountNumber}")
	public AccountResponse getAccountByNumber(@PathVariable String accountNumber) {
		return accountService.getAccountByNumber(accountNumber);
	}
	
//	@PatchMapping("/{accountNumber}/deposit")
//	public AccountResponse deposit(@PathVariable String accountNumber, @RequestBody DepositRequest request) {
//		
//		return accountService.deposit(accountNumber, request);
//	}
	
	
//	@PatchMapping("{accountNumber}/withdraw")
//	public AccountResponse withdraw(@PathVariable String accountNumber,@RequestBody WithdrawRequest request) {
//		
//		return accountService.withdraw(accountNumber, request);
//				
//	}
	
//	@PostMapping("/transfer")
//	public AccountResponse transfer(@RequestBody TransferRequest request) {
//		return accountService.transfer(request);
//	}
	
	
	@PatchMapping("/{accountNumber}/block")
	public AccountResponse blockAccount(@PathVariable String accountNumber) {
		return accountService.blockAccount(accountNumber);
	}
	
	@PatchMapping("/{accountNumber}/close")
	public AccountResponse closeAccount(@PathVariable String accountNumber) {
		return accountService.closeAccount(accountNumber);
	}
	
	@PatchMapping("/{accountNumber}/activate")
	public AccountResponse activateAccount(@PathVariable String accountNumber) {
		return accountService.activateAccount(accountNumber);
		
	}
	
	@PatchMapping("/{accountNumber}/deposit")
	public ResponseEntity<?> deposit(
	        @PathVariable String accountNumber,
	        @RequestBody DepositRequest request,
	        HttpServletRequest httpRequest) {
		
		
		System.out.println("Deposit Controller Hit");

	    String authHeader = httpRequest.getHeader("Authorization");
	    accountService.deposit(accountNumber, request);

	    // create transaction request
	    TransactionRequest txRequest = new TransactionRequest();
	    txRequest.setAccountNumber(accountNumber);
	    txRequest.setAmount(request.getAmount());
        
	    System.out.println("Auth Header in Account Controller = " + authHeader);
	    
	    transactionClient.deposit(authHeader, txRequest);

	    return ResponseEntity.ok("Amount deposited successfully");
	}
	
	@PatchMapping("/{accountNumber}/withdraw")
	public ResponseEntity<?> withdraw(
	        @PathVariable String accountNumber,
	        @RequestBody WithdrawRequest request,
	        HttpServletRequest httpRequest) {

	    System.out.println("STEP 1");

	    String authHeader =
	            httpRequest.getHeader("Authorization");

	    System.out.println("STEP 2");

	    accountService.withdraw(
	            accountNumber,
	            request);

	    System.out.println("STEP 3");

	    TransactionRequest txRequest =
	            new TransactionRequest();

	    txRequest.setAccountNumber(accountNumber);
	    txRequest.setAmount(request.getAmount());

	    System.out.println("STEP 4");
	    System.out.println("CALLING WITHDRAW FEIGN");

	    transactionClient.withdraw(
	            authHeader,
	            txRequest);

	    System.out.println("STEP 5");

	    return ResponseEntity.ok(
	            "Amount withdrawn successfully");
	}
	
	@PostMapping("/transfer")
	public ResponseEntity<?> transfer(
	        @RequestBody TransferRequest request,
	        HttpServletRequest httpRequest) {

	    System.out.println("TRANSFER STEP 1");

	    String authHeader =
	            httpRequest.getHeader("Authorization");

	    System.out.println("TRANSFER STEP 2");

	    accountService.transfer(request);

	    System.out.println("TRANSFER STEP 3");

	    TransferTransactionRequest txRequest =
	            new TransferTransactionRequest();

	    txRequest.setFromAccountNumber(
	            request.getFromAccountNumber());

	    txRequest.setToAccountNumber(
	            request.getToAccountNumber());

	    txRequest.setAmount(
	            request.getAmount());

	    System.out.println("TRANSFER STEP 4");

	    transactionClient.transfer(
	            authHeader,
	            txRequest);

	    System.out.println("TRANSFER STEP 5");

	    return ResponseEntity.ok(
	            "Amount transferred successfully");
	
	}
	
	
	
	

}
