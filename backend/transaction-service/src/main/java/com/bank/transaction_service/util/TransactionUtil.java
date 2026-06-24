package com.bank.transaction_service.util;

public class TransactionUtil {

	public static String generatedTransactionId() {
		return "TXN" + System.currentTimeMillis();
	}
}
