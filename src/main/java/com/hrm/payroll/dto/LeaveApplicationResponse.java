package com.hrm.payroll.dto;

import com.hrm.payroll.enums.LeaveStatus;
import com.hrm.payroll.enums.LeaveType;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LeaveApplicationResponse {

	private Long id;

	private Long employeeId;

	private String employeeName;

	private LeaveType leaveType;

	private LocalDate startDate;

	private LocalDate endDate;

	private int days;

	private LeaveStatus status;
}