package com.bank.account_service.service;

import com.bank.account_service.dto.AccountResponse;
import com.bank.account_service.dto.CreateAccountRequest;
import com.bank.account_service.dto.DepositRequest;
import com.bank.account_service.dto.TransferRequest;
import com.bank.account_service.dto.WithdrawRequest;

public interface AccountService {
	
	AccountResponse createAccount(CreateAccountRequest request);
    AccountResponse getAccountByNumber(String accountNumber);
    AccountResponse deposit(String accountNumber, DepositRequest request);
    AccountResponse withdraw(String accountNumber,WithdrawRequest request);
    AccountResponse transfer(TransferRequest request);
    AccountResponse blockAccount(String accountNumber);
    AccountResponse closeAccount(String accountNumber);
    AccountResponse activateAccount(String accountNumber);
}
