package com.example.demo.repo;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.UserEntity;
import java.util.List;


public interface UserRepo extends JpaRepository<UserEntity, Serializable> {

	public UserEntity findByEmail(String email);
}
