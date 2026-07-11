package com.example.leave_management.service;

import com.example.leave_management.dto.Cale;
import com.example.leave_management.dto.EmpDash;
import com.example.leave_management.dto.ManagerDash;
import com.example.leave_management.dto.OnLeave;
import com.example.leave_management.model.LeaveRequest;
import com.example.leave_management.model.User;
import com.example.leave_management.repository.LeaveRepository;
import com.example.leave_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DashService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private LeaveRepository leaveRepository;

    public EmpDash getEmpstats(String email) {
        User user = userRepository.findByEmail(email);
        EmpDash dash = new EmpDash();
        dash.remainingLeaves=user.getLeaveBalance();
        dash.leavesTaken=20-user.getLeaveBalance();
        dash.approved=leaveRepository.findByUserEmailAndStatus(email,"APPROVED").size();
        dash.rejected=leaveRepository.findByUserEmailAndStatus(email,"REJECTED").size();
        dash.pending=leaveRepository.findByUserEmailAndStatus(email,"PENDING").size();
        return dash;
    }

    public List<Cale> getcalendar(String email){
        return leaveRepository
                .findByUserEmail(email)
                .stream()
                .map(leave -> {
                    Cale dto = new Cale();
                    dto.start=leave.getStartDate();
                    dto.end=leave.getEndDate();
                    dto.status= leave.getStatus();
                    return dto;
                })
                .toList();
    }

    public ManagerDash getManagerstats() {
        ManagerDash dash = new ManagerDash();
        dash.approved=leaveRepository.findByStatus("APPROVED").size();
        dash.rejected=leaveRepository.findByStatus("REJECTED").size();
        dash.pending=leaveRepository.findByStatus("PENDING").size();
        return dash;
    }

    public List<OnLeave> getEmployeesOnLeaveToday(){
        LocalDate today = LocalDate.now();
        return leaveRepository
                .findByStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                        "APPROVED",
                        today,
                        today
                )
                .stream()
                .map(leave -> {
                    OnLeave dto = new OnLeave();
                    dto.name = leave.getUser().getName();
                    dto.type = leave.getLeaveType();
                    return dto;
                })
                .toList();
    }
}
