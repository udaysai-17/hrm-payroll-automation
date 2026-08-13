package com.hrm.payroll.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SalaryStructureResponse {

	private Long id;

	private Long employeeId;

	private String employeeName;

	private BigDecimal basicSalary;

	private BigDecimal hra;

	private BigDecimal specialAllowance;

	private BigDecimal grossSalary;

	private BigDecimal deductions;

	private BigDecimal netSalary;

	private LocalDate effectiveFrom;
}