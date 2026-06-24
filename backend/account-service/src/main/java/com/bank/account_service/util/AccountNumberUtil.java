package com.bank.account_service.util;

public class AccountNumberUtil {
	
	public static String generateAccountNUmber() {
		
		return "ACC" + System.currentTimeMillis();
	}

}
