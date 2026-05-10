package com.turing.jpa.turing_jpa_mvc.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.turing.jpa.turing_jpa_mvc.model.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{

	User findByUsername(String username);
}
