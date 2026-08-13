package com.hrm.payroll.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PayrollResponse {

	private Long employeeId;

	private String employeeCode;

	private String employeeName;

	private String department;

	private String designation;

	private String payPeriod;

	private BigDecimal basicSalary;

	private BigDecimal hra;

	private BigDecimal specialAllowance;

	private BigDecimal grossSalary;

	private BigDecimal deductions;

	private BigDecimal netSalary;

	private int clBalance;

	private int slBalance;

	private int elBalance;
}