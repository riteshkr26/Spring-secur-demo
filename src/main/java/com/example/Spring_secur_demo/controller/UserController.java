package com.example.Spring_secur_demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.example.Spring_secur_demo.model.User;
import com.example.Spring_secur_demo.service.UserService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;

    // GET all users (ADMIN only)
    @GetMapping("/all")
    @PreAuthorize("hasRole('ADMIN')")
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    // POST: create new user
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.saveUser(user);
    }

    // PUT: update user by ID
    @PutMapping("/update/{id}")
    public String updateUser(

            @PathVariable int id,
            @RequestBody Map<String, String> request) {

        String newUsername = request.get("newUsername");
        String newPassword = request.get("newPassword");
        System.out.println("UPDATE CALLED");
        User updated = service.updateUserById(id, newUsername, newPassword);
        if (updated != null) {
            return "User with ID " + id + " updated successfully!";
        } else {
            return "User with ID " + id + " not found.";
        }
    }

    // DELETE: delete user by ID (ADMIN only)
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteUserById(@PathVariable int id) {
        boolean deleted = service.deleteUserById(id);
        if (deleted) {
            return "User with ID " + id + " deleted successfully!";
        } else {
            return "User with ID " + id + " not found.";
        }
    }

}
