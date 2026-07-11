package com.example.leave_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.leave_management.model.User;

public interface UserRepository extends JpaRepository<User,Long> {
    User findByEmail(String email);
}
