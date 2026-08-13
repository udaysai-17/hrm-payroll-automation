package com.hrm.payroll.entity;

import com.hrm.payroll.enums.PayslipStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "payslips")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Payslip {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "employee_id", nullable = false)
	private Employee employee;

	@Column(nullable = false)
	private String payPeriod;

	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal basicSalary;

	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal hra;

	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal specialAllowance;

	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal grossSalary;

	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal deductions;

	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal netSalary;

	private int clBalance;

	private int slBalance;

	private int elBalance;

	private String pdfPath;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private PayslipStatus status = PayslipStatus.GENERATED;

	@Column(nullable = false)
	private LocalDate generatedDate;
}