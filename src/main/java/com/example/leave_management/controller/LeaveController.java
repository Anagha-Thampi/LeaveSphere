package com.example.leave_management.controller;

import com.example.leave_management.dto.LeaveReq;
import com.example.leave_management.model.LeaveRequest;
import com.example.leave_management.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import java.util.List;

@RestController
@RequestMapping("/leave")
@CrossOrigin(origins = "*")

public class LeaveController {
    @Autowired
    LeaveService leaveService;

    @PostMapping
    public LeaveRequest applyLeave(@RequestBody LeaveReq dto, Authentication authentication){
        String email = authentication.getName();
        return leaveService.applyLeave(dto, email);
    }

    @GetMapping
    public List<LeaveRequest> getLeaveRequests(Authentication authentication){
        String email = authentication.getName();
        return leaveService.getUserLeaves(email);
    }
    @GetMapping("/{id}")
    public LeaveRequest getLeaveRequestById(@PathVariable Long id){
        return leaveService.getLeaveRequestById(id);
    }

    @PutMapping("/{id}")
    public LeaveRequest updateLeaveRequest(@PathVariable Long id,@RequestBody LeaveReq leave){
        return leaveService.updateLeaveRequest(id, leave);
    }

    @GetMapping("/pending")
    public List<LeaveRequest> getPendingLeaveRequests(){
        return leaveService.getPendingLeaveRequests();
    }

    @GetMapping("/all")
    public List<LeaveRequest> getAllLeaveRequests(){
        return leaveService.getAllLeaveRequests();
    }

    @PutMapping("/approve/{id}")
    public LeaveRequest approveLeaveRequest(@PathVariable Long id,Authentication authentication){
        return leaveService.approveLeave(id);
    }

    @PutMapping("/reject/{id}")
    public LeaveRequest rejectLeaveRequest(@PathVariable Long id){
        return leaveService.rejectLeave(id);
    }

    @DeleteMapping("/{id}")
    public String deleteLeave(@PathVariable Long id){
        leaveService.deleteLeave(id);
        return "Deleted successfully";
    }

    @GetMapping("/employee/{userId}")
    public List<LeaveRequest> getEmployeeHistory(@PathVariable Long userId){
        return leaveService.getEmployeeHistory(userId);
    }

}
