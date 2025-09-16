package com.example.makeupinventoryy.Config;

import com.example.makeupinventoryy.Model.User;
import com.example.makeupinventoryy.Repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SeedConfig {
    @Bean
    CommandLineRunner seedUsers(UserRepository userRepository, PasswordEncoder encoder){
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                User u = new User();
                u.setUsername("admin");
                u.setPassword(encoder.encode("admin123")); // BCrypt
                u.setRole("ROLE_ADMIN");
                u.setEmail("admin@example.com");
                userRepository.save(u);
            }
        };
    }
}
