package com.hrm.payroll.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SalaryStructureRequest {

	@NotNull(message = "Employee ID is required")
	private Long employeeId;

	@NotNull(message = "Basic salary is required")
	@DecimalMin(value = "0.0", message = "Basic salary cannot be negative")
	private BigDecimal basicSalary;

	@NotNull(message = "HRA is required")
	@DecimalMin(value = "0.0", message = "HRA cannot be negative")
	private BigDecimal hra;

	@NotNull(message = "Special allowance is required")
	@DecimalMin(value = "0.0", message = "Special allowance cannot be negative")
	private BigDecimal specialAllowance;

	@NotNull(message = "Deductions are required")
	@DecimalMin(value = "0.0", message = "Deductions cannot be negative")
	private BigDecimal deductions;

	@NotNull(message = "Effective date is required")
	private LocalDate effectiveFrom;
}