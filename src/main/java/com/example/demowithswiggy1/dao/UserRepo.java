package com.example.demowithswiggy1.dao;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demowithswiggy1.model.*;


public interface UserRepo extends JpaRepository<User,Integer> {
Optional<User> findByEmail(String email);
}