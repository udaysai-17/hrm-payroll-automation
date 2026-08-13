package com.hrm.payroll.service;

import com.hrm.payroll.dto.PayrollResponse;

public interface PayrollService {

	PayrollResponse processPayroll(Long employeeId, String payPeriod);

	PayrollResponse getPayroll(Long employeeId, String payPeriod);
}