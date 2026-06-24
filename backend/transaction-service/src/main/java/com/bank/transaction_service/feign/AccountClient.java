package com.bank.transaction_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.bank.account_service.dto.AccountResponse;

@FeignClient(name="account-service")
public interface AccountClient {
	
	@GetMapping("/api/accounts/{accountNumber}")
	AccountResponse getAccount(@PathVariable String accountNumber);
	
	

}
