package com.hrm.payroll.repository;

import com.hrm.payroll.entity.LeaveApplication;
import com.hrm.payroll.enums.LeaveStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveApplicationRepository extends JpaRepository<LeaveApplication, Long> {

    List<LeaveApplication> findByEmployeeId(Long employeeId);

    List<LeaveApplication> findByEmployeeIdAndStatus(
            Long employeeId,
            LeaveStatus status
    );

    List<LeaveApplication> findByStatus(LeaveStatus status);
}