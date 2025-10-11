package com.taskmanager.taskforge.service;

import com.taskmanager.taskforge.dto.RegisterDto;
import com.taskmanager.taskforge.model.User;
import com.taskmanager.taskforge.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {


    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public void registerUser(RegisterDto Registerdto) {
        if (userRepository.findByUsername(Registerdto.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username is already taken, pick a more creative one.");
        }
        User newUser = new User();
        newUser.setUsername(Registerdto.getUsername());
        newUser.setPassword(passwordEncoder.encode(Registerdto.getPassword()));
        userRepository.save(newUser);
    }
}