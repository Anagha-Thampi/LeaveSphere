package com.example.leave_management.dto;

import java.time.LocalDate;

public class LeaveReq {

    public Long id;

    public String leaveType;
    public String reason;

    public LocalDate startDate;
    public LocalDate endDate;

    public String status;

    public Long userId;
}