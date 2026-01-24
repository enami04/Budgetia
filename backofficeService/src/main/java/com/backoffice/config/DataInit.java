package com.backoffice.config;

import com.backoffice.model.Admin;
import com.backoffice.repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataInit {

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Bean
    CommandLineRunner initAdmin(AdminRepository adminRepository) {
        return args -> {
            if (adminRepository.findByEmail("admin@budgetia.com").isEmpty()) {
                Admin admin = new Admin();
                admin.setEmail("admin@budgetia.com");
                admin.setPassword(encoder.encode("admin"));

                adminRepository.save(admin);
                System.out.println("✅ Admin créé par défaut");
            }
        };
    }
}
