package com.hrm.payroll.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true)
	private String employeeCode;

	@Column(nullable = false)
	private String name;

	@Column(nullable = false, unique = true)
	private String email;

	private String department;

	private String designation;

	@OneToOne
	@JoinColumn(name = "user_id", unique = true)
	private User user;

	@OneToOne(mappedBy = "employee", cascade = CascadeType.ALL)
	private LeaveBalance leaveBalance;
}