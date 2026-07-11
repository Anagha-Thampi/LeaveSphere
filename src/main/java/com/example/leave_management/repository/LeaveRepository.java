package com.example.leave_management.repository;

import com.example.leave_management.model.LeaveRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public interface LeaveRepository extends JpaRepository<LeaveRequest,Long> {
    List<LeaveRequest> findByStatus(String status);
    LeaveRequest findById(long id);
    List <LeaveRequest> findByUserId(long Id, Sort sort);

    List<LeaveRequest> findByUserEmail(String email);
    List<LeaveRequest> findByStatusAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            String status,
            LocalDate StartDate,
            LocalDate EndDate
    );
    List<LeaveRequest> findByUserEmailAndStatus(String email, String status);
}

