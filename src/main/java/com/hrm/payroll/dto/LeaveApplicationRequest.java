package com.hrm.payroll.dto;

import com.hrm.payroll.enums.LeaveType;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LeaveApplicationRequest {

	@NotNull(message = "Employee ID is required")
	private Long employeeId;

	@NotNull(message = "Leave type is required")
	private LeaveType leaveType;

	@NotNull(message = "Start date is required")
	@FutureOrPresent(message = "Start date cannot be in the past")
	private LocalDate startDate;

	@NotNull(message = "End date is required")
	@FutureOrPresent(message = "End date cannot be in the past")
	private LocalDate endDate;
}