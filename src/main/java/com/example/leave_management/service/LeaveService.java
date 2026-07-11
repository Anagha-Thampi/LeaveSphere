package com.example.leave_management.service;

import com.example.leave_management.dto.LeaveReq;
import com.example.leave_management.model.LeaveRequest;
import com.example.leave_management.model.User;
import com.example.leave_management.repository.LeaveRepository;
import com.example.leave_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class LeaveService {
    @Autowired
    private LeaveRepository leaveRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private EmailService emailService;

    public LeaveRequest applyLeave(LeaveReq req,String email){
        User user = userRepository.findByEmail(email);
        if(req.startDate.isAfter(req.endDate)){
            throw new RuntimeException("Start date cannot be after end date");
        }
        LeaveRequest  leave = new LeaveRequest();
        leave.setLeaveType(req.leaveType);
        leave.setReason(req.reason);
        leave.setStartDate(req.startDate);
        leave.setEndDate(req.endDate);
        leave.setStatus("PENDING");
        leave.setUser(user);
        if(user.getLeaveBalance()<ChronoUnit.DAYS.between(req.startDate,req.endDate)){
            throw new RuntimeException("Insufficient leave balance");
        }
        emailService.sendMail(
                "240228@tkmce.ac.in",
                "New Leave Request",
                user.getName() + " has applied for " +
                        leave.getLeaveType() + " from " +
                        leave.getStartDate() + " to " +
                        leave.getEndDate());
        return  leaveRepository.save(leave);
    }

    public List<LeaveRequest> getAllLeaveRequests(){
        return leaveRepository.findAll(Sort.by(Sort.Direction.DESC,"id"));
    }

    public LeaveRequest getLeaveRequestById(Long id){
        return leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));
    }

    public LeaveRequest updateLeaveRequest(Long id,LeaveReq leave){
        LeaveRequest leaveRequest = getLeaveRequestById(id);
        leaveRequest.setLeaveType(leave.leaveType);
        leaveRequest.setReason(leave.reason);
        leaveRequest.setStartDate(leave.startDate);
        leaveRequest.setEndDate(leave.endDate);

        return  leaveRepository.save(leaveRequest);
    }
    public List<LeaveRequest> getPendingLeaveRequests(){
        return leaveRepository.findByStatus("PENDING");
    }

    public LeaveRequest approveLeave(Long id){
        LeaveRequest leaveRequest = getLeaveRequestById(id);
        User user = userRepository.findByEmail(leaveRequest.getUser().getEmail());
        long l=user.getLeaveBalance()-ChronoUnit.DAYS.between(leaveRequest.getStartDate(),leaveRequest.getEndDate())-1;
        user.setLeaveBalance(l);
        leaveRequest.setStatus("APPROVED");
        emailService.sendMail(
                leaveRequest.getUser().getEmail(),
                "Leave Request Approved",
                "Your leave request has been approved.\n\n"
                        +
                        "Leave Type: "
                        + leaveRequest.getLeaveType());
        return  leaveRepository.save(leaveRequest);
    }

    public LeaveRequest rejectLeave(Long id){
        LeaveRequest leaveRequest = getLeaveRequestById(id);
        leaveRequest.setStatus("REJECTED");
        emailService.sendMail(
                leaveRequest.getUser().getEmail(),
                "Leave Request Rejected",
                "Your leave request has been rejected.\n\n"
                        +
                        "Leave Type: "
                        + leaveRequest.getLeaveType()
        );
        return  leaveRepository.save(leaveRequest);
    }

    public List<LeaveRequest> getUserLeaves(String email){
        User user = userRepository.findByEmail(email);
        return leaveRepository.findByUserId(user.getId(), Sort.by(Sort.Direction.DESC, "id"));
    }
    public void deleteLeave(Long id){
        LeaveRequest leave = leaveRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));
        if(!leave.getStatus().equals("PENDING")){
            throw new RuntimeException("Only pending leaves can be deleted");
        }
        leaveRepository.delete(leave);
    }

    public List<LeaveRequest> getEmployeeHistory(Long userId){
        return leaveRepository.findByUserId(userId, Sort.by(Sort.Direction.DESC, "id"));
    }
}
