package com.salle.salle.service;

import java.util.List;
import java.util.Optional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.salle.salle.model.User_Salle;
import com.salle.salle.repository.UserSalleRepository;

@Service
public class UserSalleService {

    private final UserSalleRepository userSalleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserSalleService(UserSalleRepository userSalleRepository,
                            PasswordEncoder passwordEncoder) {
        this.userSalleRepository = userSalleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User_Salle registerUser(User_Salle user) {
        String hashedPassword = passwordEncoder.encode(user.getPassword());
        user.setPassword(hashedPassword);
        return userSalleRepository.save(user);
    }

    public List<User_Salle> getAllUsers() {
        return userSalleRepository.findAll();
    }

    public Optional<User_Salle> getUserById(Long id) {
        return userSalleRepository.findById(id);
    }

    public Optional<User_Salle> findByUsername(String username) {
        return userSalleRepository.findByUsername(username);
    }
}


