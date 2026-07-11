package com.example.leave_management.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
public class LeaveRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Getter
    private long id;

    @Setter @Getter
    private String leaveType;

    @Setter @Getter
    private LocalDate startDate;

    @Setter @Getter
    private LocalDate endDate;

    @Setter @Getter
    private String reason;

    @Setter @Getter
    private String status;

    @Setter
    @Getter
    @ManyToOne
    private User user;
}