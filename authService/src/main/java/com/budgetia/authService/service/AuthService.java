package com.budgetia.authService.service;

import com.budgetia.authService.model.User;
import com.budgetia.authService.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;

    public User register(User user) {
        user.setCreatedAt(new Date());
        user.setRole("USER");
        return userRepository.save(user);
    }

    public Optional<User> getByFirebaseUid(String firebaseUid) {
        return userRepository.findByFirebaseUid(firebaseUid);
    }
}
