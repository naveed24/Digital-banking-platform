package com.bank.account_service.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bank.account_service.dto.AccountResponse;
import com.bank.account_service.dto.CreateAccountRequest;
import com.bank.account_service.dto.DepositRequest;
import com.bank.account_service.dto.TransferRequest;
import com.bank.account_service.dto.WithdrawRequest;
import com.bank.account_service.entity.Account;
import com.bank.account_service.entity.AccountStatus;
import com.bank.account_service.exception.AccountBlockedException;
import com.bank.account_service.exception.AccountNotFoundException;
import com.bank.account_service.exception.InsufficientBalanceException;
import com.bank.account_service.feign.TransactionClient;
import com.bank.account_service.repository.AccountRepository;
import com.bank.account_service.util.AccountNumberUtil;



@Service
public class AccountServiceImpl implements AccountService{
	
	private final AccountRepository accountRepository;
	
	private final TransactionClient transactionClient;

	public AccountServiceImpl(AccountRepository accountRepository, TransactionClient transactionClient) {
		this.accountRepository = accountRepository;
		this.transactionClient = transactionClient;
	}

	@Override
	public AccountResponse createAccount(CreateAccountRequest request) {
		// TODO Auto-generated method stub
		
		Account account= new Account();
		
		account.setAccountNumber(AccountNumberUtil.generateAccountNUmber());
		
		account.setCustomerId(request.getCustomerId());
		
		account.setAccountType(request.getAccountType());
		
		account.setBalance(BigDecimal.ZERO);
		
		account.setAccountStatus(AccountStatus.ACTIVE);
		
		account=accountRepository.save(account);
		
		return mapToResponse(account);
		
	}
	
	
	private AccountResponse mapToResponse(Account account) {
		AccountResponse response= new AccountResponse();
		
		response.setId(account.getId());
		
		response.setAccountNumber(account.getAccountNumber());
		
		response.setCustomerId(account.getCustomerId());
		
		response.setAccountType(account.getAccountType().name());
		
		response.setBalance(account.getBalance());
		
		response.setAccountStatus(account.getAccountStatus().name());
		
		return response;
	}

	@Override
	public AccountResponse getAccountByNumber(String accountNumber) {
		// TODO Auto-generated method stub
		Account account=accountRepository.findByAccountNumber(accountNumber).orElseThrow(() -> new AccountNotFoundException("Account not found"));
		return mapToResponse(account);
	}

	@Override
	public AccountResponse deposit(String accountNumber, DepositRequest request) {
		// TODO Auto-generated method stub
		Account account=accountRepository.findByAccountNumber(accountNumber).orElseThrow(() -> new AccountNotFoundException("Account not fount"));
		validateAccountStatus(account);
		
		account.setBalance(account.getBalance().add(request.getAmount()));
		
		account=accountRepository.save(account);
		// transactionClient.createTransaction(account.getAccountNumber(), TransactionType.DEPOSIT, request.getAmount());
		return mapToResponse(account);
	}

	@Override
	public AccountResponse withdraw(String accountNumber, WithdrawRequest request) {
		// TODO Auto-generated method stub
		Account account=accountRepository.findByAccountNumber(accountNumber).orElseThrow(() -> new AccountNotFoundException("Account not found"));
		validateAccountStatus(account);
		
		if(account.getBalance().compareTo(request.getAmount())<0) {
			throw new InsufficientBalanceException("Insufficient balance");
		}
		
		account.setBalance(account.getBalance().subtract(request.getAmount()));
		
		account=accountRepository.save(account);
		// transactionClient.createTransaction(account.getAccountNumber(), TransactionType.WITHDRAW, request.getAmount());
		return mapToResponse(account);
	}

	@Override
	@Transactional
	public AccountResponse transfer(TransferRequest request) {
		// TODO Auto-generated method stub
		
		Account fromAccount=accountRepository.findByAccountNumber(request.getFromAccountNumber()).orElseThrow(() -> new AccountNotFoundException("source account not found"));
		
		Account toAccount=accountRepository.findByAccountNumber(request.getToAccountNumber()).orElseThrow(()-> new AccountNotFoundException("Destination account not found"));
		
		validateAccountStatus(fromAccount);
		validateAccountStatus(toAccount);
		
		if(fromAccount.getBalance().compareTo(request.getAmount())<0) {
			throw new InsufficientBalanceException("Insufficient balance");
		}
		fromAccount.setBalance(fromAccount.getBalance().subtract(request.getAmount()));
		
		toAccount.setBalance(toAccount.getBalance().add(request.getAmount()));
		
		accountRepository.save(fromAccount);
		
		accountRepository.save(toAccount);
		
//		transactionClient.createTransaction(fromAccount.getAccountNumber(), TransactionType.TRANSFER, request.getAmount());
		
		return mapToResponse(fromAccount);
		
	}

	@Override
	public AccountResponse blockAccount(String accountNumber) {
		// TODO Auto-generated method stub
		Account account=accountRepository.findByAccountNumber(accountNumber).orElseThrow(()-> new AccountNotFoundException("Account not found"));
		
		account.setAccountStatus(AccountStatus.BLOCKED);
		account=accountRepository.save(account);
		return mapToResponse(account);
	}

	@Override
	public AccountResponse closeAccount(String accountNumber) {
		// TODO Auto-generated method stub
		
		Account account=accountRepository.findByAccountNumber(accountNumber).orElseThrow(() -> new AccountNotFoundException("Account not found"));
		
		account.setAccountStatus(AccountStatus.CLOSED);
		
		account=accountRepository.save(account);
		
		return mapToResponse(account);
	}
	
	
	public void validateAccountStatus(Account account) {
		
		if(account.getAccountStatus() != AccountStatus.ACTIVE) {

	        throw new AccountBlockedException(
	                "Account is " +
	                account.getAccountStatus());
	    }
	}

	@Override
	public AccountResponse activateAccount(String accountNumber) {
		// TODO Auto-generated method stub
		Account account=accountRepository.findByAccountNumber(accountNumber).orElseThrow(()->new AccountNotFoundException("Account not found"));
		account.setAccountStatus(AccountStatus.ACTIVE);
		account= accountRepository.save(account);
		return mapToResponse(account);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
