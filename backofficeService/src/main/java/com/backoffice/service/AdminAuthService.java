package com.backoffice.service;

import com.backoffice.model.Admin;
import com.backoffice.repository.AdminRepository;
import com.backoffice.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;


 @Service
 @RequiredArgsConstructor
 public class AdminAuthService {

     private final AdminRepository adminRepository;
     private final JwtUtil jwtUtil;
     private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

     public String login(String email, String password) {
         Admin admin = adminRepository.findByEmail(email)
                 .orElseThrow(() -> new RuntimeException("Admin not found"));

         if (!encoder.matches(password, admin.getPassword())) {
             throw new RuntimeException("Invalid password");
         }

         return jwtUtil.generateToken(email);
     }
 }

