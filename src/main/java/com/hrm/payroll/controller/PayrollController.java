package com.hrm.payroll.controller;

import com.hrm.payroll.dto.PayrollResponse;
import com.hrm.payroll.service.PayrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payroll")
@RequiredArgsConstructor
public class PayrollController {

	private final PayrollService payrollService;

	@PostMapping("/process/{employeeId}")
	public ResponseEntity<PayrollResponse> processPayroll(@PathVariable Long employeeId,
			@RequestParam String payPeriod) {

		return ResponseEntity.ok(payrollService.processPayroll(employeeId, payPeriod));
	}

	@GetMapping("/{employeeId}")
	public ResponseEntity<PayrollResponse> getPayroll(@PathVariable Long employeeId, @RequestParam String payPeriod) {

		return ResponseEntity.ok(payrollService.getPayroll(employeeId, payPeriod));
	}
}