package com.hrm.payroll.dto;

import com.hrm.payroll.enums.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequest {

	private String username;
	private String password;
	private Role role;
	private Long employeeId;
}