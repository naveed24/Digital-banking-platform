package com.bank.auth_service.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.bank.auth_service.exception.EmailAlreadyExistsException;
import com.bank.auth_service.exception.InvalidCredentialsException;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(EmailAlreadyExistsException.class)

	public ResponseEntity<String> handleEmailAlreadyExists(EmailAlreadyExistsException ex){
		return new ResponseEntity<>(ex.getMessage(),HttpStatus.BAD_REQUEST);
	}
	
	public ResponseEntity<String> handleInvalidCredentials(InvalidCredentialsException ex){
		return new ResponseEntity<>(
				ex.getMessage(),HttpStatus.UNAUTHORIZED);
	}
}

