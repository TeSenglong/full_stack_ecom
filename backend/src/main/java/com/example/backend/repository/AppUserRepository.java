package com.example.backend.repository;

import com.example.backend.model.AppUser;
import com.example.backend.model.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Lock;

import jakarta.persistence.LockModeType;

import java.util.Optional;

// Interface: defines the app user repository operations
public interface AppUserRepository extends JpaRepository<AppUser, Long>, JpaSpecificationExecutor<AppUser> {

	// Query method: finds by email ignore case
	Optional<AppUser> findByEmailIgnoreCase(String email);

	// Boolean method: checks for a match by email ignore case
	boolean existsByEmailIgnoreCase(String email);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	// Query method: finds locked by id
	Optional<AppUser> findLockedById(Long id);

	// Method: handles count by role and enabled true
	long countByRoleAndEnabledTrue(UserRole role);
}
