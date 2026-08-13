package com.hrm.payroll.service;

import com.hrm.payroll.dto.LeaveApplicationRequest;
import com.hrm.payroll.dto.LeaveApplicationResponse;

import java.util.List;

public interface LeaveApplicationService {

	LeaveApplicationResponse applyLeave(LeaveApplicationRequest request);

	List<LeaveApplicationResponse> getAllLeaves();

	LeaveApplicationResponse getLeaveById(Long id);

	List<LeaveApplicationResponse> getLeavesByEmployee(Long employeeId);

	LeaveApplicationResponse approveLeave(Long id);

	LeaveApplicationResponse rejectLeave(Long id);
}