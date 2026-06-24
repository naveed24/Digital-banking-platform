package com.bank.transaction_service.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bank.account_service.dto.TransactionRequest;
import com.bank.transaction_service.dto.TransactionResponse;
import com.bank.transaction_service.dto.TransferTransactionRequest;
import com.bank.transaction_service.entity.Transaction;
import com.bank.transaction_service.entity.TransactionType;
import com.bank.transaction_service.repository.TransactionRepository;
import com.bank.transaction_service.util.TransactionUtil;


@Service
public class TransactionServiceImpl implements TransactionService{
	
	private final TransactionRepository transactionRepository;

	public TransactionServiceImpl(TransactionRepository transactionRepository) {
		this.transactionRepository = transactionRepository;
	}

	@Override
	public TransactionResponse createTransaction(String accountNumber, TransactionType transactionType,
			BigDecimal amount) {
		// TODO Auto-generated method stub
        Transaction transaction= new Transaction();
		
		transaction.setTransactionId(TransactionUtil.generatedTransactionId());
		transaction.setAccountNumber(accountNumber);
		transaction.setTransactionType(transactionType);
		transaction.setAmount(amount);
		transaction.setTransactionTime(LocalDateTime.now());
		transaction=transactionRepository.save(transaction);
		return mapToResponse(transaction);
	}

	@Override
	public List<TransactionResponse> getTransactionByAccount(String accountNumber) {
		// TODO Auto-generated method stub
		return transactionRepository.findByAccountNumber(accountNumber).stream().map(this::mapToResponse).toList();
		
	}
	
	private TransactionResponse mapToResponse(Transaction transaction) {
		TransactionResponse response= new TransactionResponse();
		response.setTransactionId(transaction.getTransactionId());;
		response.setAccountNumber(transaction.getAccountNumber());;
		response.setTransactionType(transaction.getTransactionType().name());
		response.setAmount(transaction.getAmount());
		response.setTransactionTime(transaction.getTransactionTime());
		
		return response;
	}

	@Override
	public List<TransactionResponse> getMinStatement(String accountNumber) {
		// TODO Auto-generated method stub
		
		
		return transactionRepository.findTop5ByAccountNumberOrderByTransactionTimeDesc(accountNumber).stream().map(this::mapToResponse).toList();
	}

	@Override
	public List<TransactionResponse> getTransactionsByAccountNumber(String accountNumber) {
		// TODO Auto-generated method stub
		
		List<Transaction> transactions=transactionRepository.findByAccountNumberOrderByTransactionTimeDesc(accountNumber);
		return transactions.stream().map(this::mapToResponse).toList();
	}
	
	@Override
	public void deposit(
	        TransactionRequest request) {

	    Transaction transaction =
	            new Transaction();

	    transaction.setAccountNumber(
	            request.getAccountNumber());

	    transaction.setAmount(
	            request.getAmount());

	    transaction.setTransactionType(
	            TransactionType.DEPOSIT);

	    transaction.setTransactionTime(
	            LocalDateTime.now());
	    
	    transaction.setTransactionId(
	            TransactionUtil.generatedTransactionId());

	    transactionRepository.save(
	            transaction);
	}

	@Override
	public void withdraw(TransactionRequest request) {
		// TODO Auto-generated method stub
		 Transaction transaction =
		            new Transaction();

		    transaction.setAccountNumber(
		            request.getAccountNumber());

		    transaction.setAmount(
		            request.getAmount());

		    transaction.setTransactionType(
		            TransactionType.WITHDRAW);

		    transaction.setTransactionTime(
		            LocalDateTime.now());
		    transaction.setTransactionId(
		            TransactionUtil.generatedTransactionId());

		    transactionRepository.save(
		            transaction);
	}

	@Override
	public void transfer(TransferTransactionRequest request) {
		// TODO Auto-generated method stub
		Transaction transaction=new Transaction();
		transaction.setAccountNumber(
	            request.getFromAccountNumber());

	    transaction.setAmount(
	            request.getAmount());

	    transaction.setTransactionType(
	            TransactionType.TRANSFER);

	    transaction.setTransactionTime(
	            LocalDateTime.now());
	    transaction.setTransactionId(
	            TransactionUtil.generatedTransactionId());

	    transactionRepository.save(
	            transaction);
		
	}
	
	
	
	
	
	
	
	
	
	
	
	

}
