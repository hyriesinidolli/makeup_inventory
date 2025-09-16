package com.example.makeupinventoryy.Services;

import com.example.makeupinventoryy.DTO.LoginRequest;
import com.example.makeupinventoryy.DTO.RegisterRequest;
import com.example.makeupinventoryy.Model.User;
import com.example.makeupinventoryy.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private AuthenticationManager authenticationManager;

    public User register(RegisterRequest req) {
        // Unik username
        if (userRepository.findByUsername(req.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username already taken");
        }

        User u = new User();
        u.setUsername(req.getUsername());
        u.setPassword(passwordEncoder.encode(req.getPassword()));

        // normalizo rolin
        String role = req.getRole();
        if (role == null || role.isBlank()) role = "ROLE_USER";
        if (!role.startsWith("ROLE_")) role = "ROLE_" + role.toUpperCase();
        u.setRole(role);

        return userRepository.save(u);
    }

    public String login(LoginRequest req) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword())
        );
        // në këtë version pa JWT, thjesht kthejmë një mesazh ok
        return "OK";
    }
}
