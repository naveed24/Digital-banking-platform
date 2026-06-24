package com.bank.auth_service.service;

import com.bank.auth_service.dto.LoginRequest;
import com.bank.auth_service.dto.LoginResponse;
import com.bank.auth_service.dto.RegisterRequest;
import com.bank.auth_service.dto.RegisterResponse;

public interface AuthService {

	RegisterResponse register(RegisterRequest request);
	
	LoginResponse login(
            LoginRequest request);
}
