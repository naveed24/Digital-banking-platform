package com.bank.transaction_service.service;

import java.math.BigDecimal;
import java.util.List;

import com.bank.account_service.dto.TransactionRequest;
import com.bank.transaction_service.dto.TransactionResponse;
import com.bank.transaction_service.dto.TransferTransactionRequest;
import com.bank.transaction_service.entity.TransactionType;

public interface TransactionService {
	
	TransactionResponse createTransaction(String accountNumber, TransactionType transactionType, BigDecimal amount);
	
	List<TransactionResponse> getTransactionByAccount(String accountNumber);
	List<TransactionResponse> getMinStatement(String accountNumber);
    List<TransactionResponse> getTransactionsByAccountNumber(String accountNumber);
    
    void deposit(TransactionRequest request);

    void withdraw(TransactionRequest request);
    
    void transfer(TransferTransactionRequest request);
}
