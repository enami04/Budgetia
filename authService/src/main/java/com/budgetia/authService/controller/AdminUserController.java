package com.budgetia.authService.controller;



import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.budgetia.authService.model.User;
import com.budgetia.authService.repository.UserRepository;

@RestController
@RequestMapping("/api/admin")
public class AdminUserController {

    private final UserRepository userRepository;

    public AdminUserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    //imane ajoute pour backoffice
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}