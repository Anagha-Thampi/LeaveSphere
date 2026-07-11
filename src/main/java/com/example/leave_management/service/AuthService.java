package com.example.leave_management.service;

import com.example.leave_management.config.JwtUtil;
import com.example.leave_management.model.User;
import com.example.leave_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service

public class AuthService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    public User register(User user) {
        validatePassword(user.getPassword());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setLeaveBalance(20);
        return userRepository.save(user);
    }

    private void validatePassword(String password){

        if(!password.matches(
                "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!?.*]).{8,}$"
        )){
            throw new RuntimeException(
                    "Password must contain at least 8 characters, one uppercase letter, one lowercase letter, one number and one special character."
            );
        }
    }

    public String login(String email, String password,String role) {
        User user = userRepository.findByEmail(email);
        if(user == null){ return null; }

        if(!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("You are not authorized to login through this portal.");
        }
        return jwtUtil.generateToken(user.getEmail());
    }
}
