package com.example.Spring_secur_demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.Spring_secur_demo.model.User;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<User, Integer> {
    User findByUsername(String username);
    List<User> findByRole(String role);
    void deleteByRole(String role);
}
