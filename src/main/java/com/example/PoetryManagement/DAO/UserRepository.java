package com.example.PoetryManagement.DAO;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


public interface UserRepository extends JpaRepository<UserTable,Long> {

	Optional<UserTable> findByUsername(String username);
	
}
