package com.example.leave_management.controller;

import com.example.leave_management.dto.Cale;
import com.example.leave_management.dto.EmpDash;
import com.example.leave_management.dto.ManagerDash;
import com.example.leave_management.dto.OnLeave;
import com.example.leave_management.service.DashService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/dashboard")

public class DashController {
    @Autowired
    DashService dashService;

    @GetMapping("/emp/stats")
    public EmpDash stats(Authentication authentication){
        String email = authentication.getName();
        return dashService.getEmpstats(email);
    }

    @GetMapping("/emp/calendar")
    public List<Cale> calendar(Authentication authentication){
        String email = authentication.getName();
        return dashService.getcalendar(email);
    }

    @GetMapping("/manager/stats")
    public ManagerDash stats(){
        return dashService.getManagerstats();
    }

    @GetMapping("/manager/onleave")
    public List<OnLeave> getEmpOnLeave(){
        return dashService.getEmployeesOnLeaveToday();
    }
}
