package com.bank.account_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	
	@ExceptionHandler(InsufficientBalanceException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public String handleInsufficientBalance(InsufficientBalanceException ex) {
		return ex.getMessage();
	}
	
	@ExceptionHandler(
	        AccountNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public String handleAccountNotFound(
	        AccountNotFoundException ex) {

	    return ex.getMessage();
	}
	
	
	@ExceptionHandler(AccountBlockedException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public String handleAccountBlocked(AccountBlockedException ex) {
		return ex.getMessage();
	}

}
