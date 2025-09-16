package com.example.makeupinventoryy.Services;

import com.example.makeupinventoryy.Model.User;
import com.example.makeupinventoryy.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Merr të gjithë user-at
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Merr user sipas ID
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // Ruaj user
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    // Fshij user
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // Kontrollo nëse ekziston username
    public boolean existsByUsername(String username) {
        return userRepository.findByUsername(username).isPresent();
    }
}