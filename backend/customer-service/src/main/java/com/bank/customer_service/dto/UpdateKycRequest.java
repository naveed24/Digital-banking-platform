package com.bank.customer_service.dto;

import com.bank.customer_service.entity.KycStatus;

public class UpdateKycRequest {
	private KycStatus kycStatus;

	public KycStatus getKycStatus() {
		return kycStatus;
	}

	public void setKycStatus(KycStatus kycStatus) {
		this.kycStatus = kycStatus;
	}
	
	

}
