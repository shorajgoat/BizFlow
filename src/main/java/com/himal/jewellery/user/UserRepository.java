package com.himal.jewellery.user;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserRepository extends JpaRepository<User,Long>{
	Optional<User>findByUsername(String username);
	Page<User> findByRole(String role, Pageable pageable);

}
