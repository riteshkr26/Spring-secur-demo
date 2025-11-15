package com.example.Spring_secur_demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.Spring_secur_demo.dao.UserRepo;
import com.example.Spring_secur_demo.model.User;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    // GET all users
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // CREATE new user
    public User saveUser(User user) {
        user.setPassword(encoder.encode(user.getPassword())); // encode password
        return repo.save(user);
    }

    // UPDATE user by ID
    @Transactional
    public User updateUserById(int id, String newUsername, String newPassword) {
        return repo.findById(id).map(user -> {
            if (newUsername != null && !newUsername.isEmpty()) {
                user.setUsername(newUsername);
            }
            if (newPassword != null && !newPassword.isEmpty()) {
                user.setPassword(encoder.encode(newPassword));
            }
            return user; // saved automatically because of @Transactional
        }).orElse(null);
    }

    // DELETE user by ID
    public boolean deleteUserById(int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
