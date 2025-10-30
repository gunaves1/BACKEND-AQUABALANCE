package com.aquaBalance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aquaBalance.entities.Login;

public interface LoginRepository extends JpaRepository<Login, Long>{
	Login findByEmail(String email);
}
