package com.bank.auth_service.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.bank.auth_service.entity.Role;
import com.bank.auth_service.entity.RoleType;
import com.bank.auth_service.repository.RoleRepository;

@Configuration
public class DataInitializer {

	
	@Bean
	CommandLineRunner init(RoleRepository roleRepository) {
		
		return args ->{
			if(roleRepository.findByRoleName(RoleType.CUSTOMER).isEmpty()) {
				Role role = new Role();
				role.setRoleName(RoleType.CUSTOMER);
				
				roleRepository.save(role);
			}
			
			if(roleRepository.findByRoleName(RoleType.ADMIN).isEmpty()) {
				Role role= new Role();
				role.setRoleName(RoleType.ADMIN);
				
				roleRepository.save(role);
			}
		};
	}
}
