package com.bank.transaction_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.transaction_service.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long>{

	
	List<Transaction> findByAccountNumber(String accountNumber);
	List<Transaction> findTop5ByAccountNumberOrderByTransactionTimeDesc(String accountNumber);
	List<Transaction> findByAccountNumberOrderByTransactionTimeDesc(String accountNumber);
}
