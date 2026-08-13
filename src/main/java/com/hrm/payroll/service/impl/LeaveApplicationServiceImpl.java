package com.hrm.payroll.service.impl;

import com.hrm.payroll.dto.LeaveApplicationRequest;
import com.hrm.payroll.dto.LeaveApplicationResponse;
import com.hrm.payroll.entity.Employee;
import com.hrm.payroll.entity.LeaveApplication;
import com.hrm.payroll.entity.LeaveBalance;
import com.hrm.payroll.enums.LeaveStatus;
import com.hrm.payroll.enums.LeaveType;
import com.hrm.payroll.repository.EmployeeRepository;
import com.hrm.payroll.repository.LeaveApplicationRepository;
import com.hrm.payroll.repository.LeaveBalanceRepository;
import com.hrm.payroll.service.LeaveApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveApplicationServiceImpl implements LeaveApplicationService {

	private final LeaveApplicationRepository leaveApplicationRepository;
	private final LeaveBalanceRepository leaveBalanceRepository;
	private final EmployeeRepository employeeRepository;

	@Override
	@Transactional
	public LeaveApplicationResponse applyLeave(LeaveApplicationRequest request) {

		Employee employee = employeeRepository.findById(request.getEmployeeId())
				.orElseThrow(() -> new RuntimeException("Employee not found with id: " + request.getEmployeeId()));

		if (request.getEndDate().isBefore(request.getStartDate())) {
			throw new RuntimeException("End date cannot be before start date");
		}

		long calculatedDays = ChronoUnit.DAYS.between(request.getStartDate(), request.getEndDate()) + 1;

		LeaveBalance balance = leaveBalanceRepository.findByEmployeeId(employee.getId())
				.orElseGet(() -> createDefaultBalance(employee));

		validateBalance(balance, request.getLeaveType(), (int) calculatedDays);

		LeaveApplication leave = new LeaveApplication();

		leave.setEmployee(employee);
		leave.setLeaveType(request.getLeaveType());
		leave.setStartDate(request.getStartDate());
		leave.setEndDate(request.getEndDate());
		leave.setDays((int) calculatedDays);
		leave.setStatus(LeaveStatus.PENDING);

		LeaveApplication saved = leaveApplicationRepository.save(leave);

		return mapToResponse(saved);
	}

	@Override
	public List<LeaveApplicationResponse> getAllLeaves() {

		return leaveApplicationRepository.findAll().stream().map(this::mapToResponse).toList();
	}

	@Override
	public LeaveApplicationResponse getLeaveById(Long id) {

		LeaveApplication leave = leaveApplicationRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Leave application not found with id: " + id));

		return mapToResponse(leave);
	}

	@Override
	public List<LeaveApplicationResponse> getLeavesByEmployee(Long employeeId) {

		if (!employeeRepository.existsById(employeeId)) {
			throw new RuntimeException("Employee not found with id: " + employeeId);
		}

		return leaveApplicationRepository.findByEmployeeId(employeeId).stream().map(this::mapToResponse).toList();
	}

	@Override
	@Transactional
	public LeaveApplicationResponse approveLeave(Long id) {

		LeaveApplication leave = leaveApplicationRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Leave application not found with id: " + id));

		if (leave.getStatus() != LeaveStatus.PENDING) {
			throw new RuntimeException("Only pending leave applications can be approved");
		}

		LeaveBalance balance = leaveBalanceRepository.findByEmployeeId(leave.getEmployee().getId())
				.orElseGet(() -> createDefaultBalance(leave.getEmployee()));

		validateBalance(balance, leave.getLeaveType(), leave.getDays());

		deductLeave(balance, leave.getLeaveType(), leave.getDays());

		leave.setStatus(LeaveStatus.APPROVED);

		leaveBalanceRepository.save(balance);

		LeaveApplication updated = leaveApplicationRepository.save(leave);

		return mapToResponse(updated);
	}

	@Override
	@Transactional
	public LeaveApplicationResponse rejectLeave(Long id) {

		LeaveApplication leave = leaveApplicationRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Leave application not found with id: " + id));

		if (leave.getStatus() != LeaveStatus.PENDING) {
			throw new RuntimeException("Only pending leave applications can be rejected");
		}

		leave.setStatus(LeaveStatus.REJECTED);

		return mapToResponse(leaveApplicationRepository.save(leave));
	}

	private LeaveBalance createDefaultBalance(Employee employee) {

		LeaveBalance balance = new LeaveBalance();

		balance.setEmployee(employee);
		balance.setCasualLeave(12);
		balance.setSickLeave(12);
		balance.setEarnedLeave(15);

		return leaveBalanceRepository.save(balance);
	}

	private void validateBalance(LeaveBalance balance, LeaveType leaveType, int days) {

		int available;

		switch (leaveType) {

		case CL:
			available = balance.getCasualLeave();
			break;

		case SL:
			available = balance.getSickLeave();
			break;

		case EL:
			available = balance.getEarnedLeave();
			break;

		default:
			throw new RuntimeException("Invalid leave type");
		}

		if (days > available) {
			throw new RuntimeException("Insufficient " + leaveType + " balance. Available: " + available);
		}
	}

	private void deductLeave(LeaveBalance balance, LeaveType leaveType, int days) {

		switch (leaveType) {

		case CL:
			balance.setCasualLeave(balance.getCasualLeave() - days);
			break;

		case SL:
			balance.setSickLeave(balance.getSickLeave() - days);
			break;

		case EL:
			balance.setEarnedLeave(balance.getEarnedLeave() - days);
			break;

		default:
			throw new RuntimeException("Invalid leave type");
		}
	}

	private LeaveApplicationResponse mapToResponse(LeaveApplication leave) {

		return new LeaveApplicationResponse(leave.getId(), leave.getEmployee().getId(), leave.getEmployee().getName(),
				leave.getLeaveType(), leave.getStartDate(), leave.getEndDate(), leave.getDays(), leave.getStatus());
	}
}