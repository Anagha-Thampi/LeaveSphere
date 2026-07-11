package com.example.leave_management.controller;

import com.example.leave_management.dto.LoginRequest;
import com.example.leave_management.dto.RegisterRequest;
import com.example.leave_management.model.User;
import com.example.leave_management.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest req) {
        User user = new User();
        user.setName(req.name);
        user.setPassword(req.password);
        user.setEmail(req.email);
        user.setRole("EMPLOYEE");
        return authService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest req) {
        String user = authService.login(req.email, req.password,req.role);
        if(user == null){
            return "Invalid email or password.";
        }
        return user;
    }

}
