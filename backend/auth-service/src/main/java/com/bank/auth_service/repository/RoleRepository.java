package com.bank.auth_service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.auth_service.entity.Role;
import com.bank.auth_service.entity.RoleType;

public interface RoleRepository extends JpaRepository<Role,Long> {

	Optional<Role> findByRoleName(RoleType roleName);
}
