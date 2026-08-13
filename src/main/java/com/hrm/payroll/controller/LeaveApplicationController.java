package com.hrm.payroll.controller;

import com.hrm.payroll.dto.LeaveApplicationRequest;
import com.hrm.payroll.dto.LeaveApplicationResponse;
import com.hrm.payroll.service.LeaveApplicationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
@RequiredArgsConstructor
public class LeaveApplicationController {

	private final LeaveApplicationService leaveApplicationService;

	@PostMapping
	public ResponseEntity<LeaveApplicationResponse> applyLeave(@Valid @RequestBody LeaveApplicationRequest request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(leaveApplicationService.applyLeave(request));
	}

	@GetMapping
	public ResponseEntity<List<LeaveApplicationResponse>> getAllLeaves() {

		return ResponseEntity.ok(leaveApplicationService.getAllLeaves());
	}

	@GetMapping("/{id}")
	public ResponseEntity<LeaveApplicationResponse> getLeaveById(@PathVariable Long id) {

		return ResponseEntity.ok(leaveApplicationService.getLeaveById(id));
	}

	@GetMapping("/employee/{employeeId}")
	public ResponseEntity<List<LeaveApplicationResponse>> getLeavesByEmployee(@PathVariable Long employeeId) {

		return ResponseEntity.ok(leaveApplicationService.getLeavesByEmployee(employeeId));
	}

	@PutMapping("/{id}/approve")
	public ResponseEntity<LeaveApplicationResponse> approveLeave(@PathVariable Long id) {

		return ResponseEntity.ok(leaveApplicationService.approveLeave(id));
	}

	@PutMapping("/{id}/reject")
	public ResponseEntity<LeaveApplicationResponse> rejectLeave(@PathVariable Long id) {

		return ResponseEntity.ok(leaveApplicationService.rejectLeave(id));
	}
}