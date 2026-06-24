package com.bank.auth_service.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.bank.auth_service.dto.LoginRequest;
import com.bank.auth_service.dto.LoginResponse;
import com.bank.auth_service.dto.RegisterRequest;
import com.bank.auth_service.dto.RegisterResponse;
import com.bank.auth_service.entity.Role;
import com.bank.auth_service.entity.RoleType;
import com.bank.auth_service.entity.User;
import com.bank.auth_service.exception.EmailAlreadyExistsException;
import com.bank.auth_service.exception.InvalidCredentialsException;
import com.bank.auth_service.repository.RoleRepository;
import com.bank.auth_service.repository.UserRepository;
import com.bank.auth_service.security.JwtUtil;

@Service
public class AuthServiceImpl implements AuthService {

	
	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEncoder;
	
	private final JwtUtil jwtUtil;
	
	
	public AuthServiceImpl(UserRepository userRepository, RoleRepository roleRepository,
			PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
		this.userRepository = userRepository;
		this.roleRepository = roleRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtil = jwtUtil;
	}


	@Override
	public RegisterResponse register(RegisterRequest request) {
		// TODO Auto-generated method stub
		if(userRepository.existsByEmail(request.getEmail())) {
			throw new EmailAlreadyExistsException("Email already registered");
		}
		
		Role customerRole = roleRepository.findByRoleName(RoleType.CUSTOMER).orElseThrow(() -> new RuntimeException("Role not found"));
		
		User user= new User();
		user.setFirstName(
		        request.getFirstName());

		user.setLastName(
		        request.getLastName());

		user.setEmail(
		        request.getEmail());
		
		user.setPassword(
		        passwordEncoder.encode(
		                request.getPassword()));
		
		user.getRoles().add(customerRole);
		
		userRepository.save(user);
		
		return new RegisterResponse(
		        "User registered successfully");
	}


	@Override
	public LoginResponse login(LoginRequest request) {
		// TODO Auto-generated method stub
		
		User user= userRepository.findByEmail(request.getEmail()).orElseThrow(()-> new InvalidCredentialsException("Invalid Email or Password"));
		
		if(!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
			throw new InvalidCredentialsException("Invalid Email or Password");
		}
		
		String token= jwtUtil.generateToken(user.getEmail());
		
		return new LoginResponse(token);
	}
	
	
}
