package com.hrm.payroll.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "leave_balances")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LeaveBalance {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@OneToOne
	@JoinColumn(name = "employee_id", nullable = false, unique = true)
	private Employee employee;

	@Column(nullable = false)
	private int casualLeave = 12;

	@Column(nullable = false)
	private int sickLeave = 12;

	@Column(nullable = false)
	private int earnedLeave = 15;
}