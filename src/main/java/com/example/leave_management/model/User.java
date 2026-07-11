package com.example.leave_management.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.jspecify.annotations.Nullable;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private long id;
    @Setter @Getter
    private String name;
    @Setter @Getter
    private String email;
    @Getter @Setter
    private String password;
    @Setter @Getter
    private String role;
    @Setter @Getter
    private long leaveBalance;

    }

