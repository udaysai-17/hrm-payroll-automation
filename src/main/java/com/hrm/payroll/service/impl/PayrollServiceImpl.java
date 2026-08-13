package com.hrm.payroll.service.impl;

import com.hrm.payroll.dto.PayrollResponse;
import com.hrm.payroll.entity.Employee;
import com.hrm.payroll.entity.LeaveBalance;
import com.hrm.payroll.entity.SalaryStructure;
import com.hrm.payroll.repository.EmployeeRepository;
import com.hrm.payroll.repository.LeaveBalanceRepository;
import com.hrm.payroll.repository.SalaryStructureRepository;
import com.hrm.payroll.service.PayrollService;
import com.hrm.payroll.service.PayslipPdfService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.hrm.payroll.entity.Payslip;
import com.hrm.payroll.enums.PayslipStatus;
import com.hrm.payroll.repository.PayslipRepository;
import com.hrm.payroll.entity.EmailLog;
import com.hrm.payroll.enums.EmailStatus;
import com.hrm.payroll.repository.EmailLogRepository;
import com.hrm.payroll.service.EmailService;

import java.time.LocalDateTime;

import java.time.LocalDate;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class PayrollServiceImpl implements PayrollService {

	private final EmployeeRepository employeeRepository;
	private final SalaryStructureRepository salaryStructureRepository;
	private final LeaveBalanceRepository leaveBalanceRepository;
	private final PayslipRepository payslipRepository;
	private final PayslipPdfService payslipPdfService;
	private final EmailService emailService;
	private final EmailLogRepository emailLogRepository;

	@Override
	public PayrollResponse processPayroll(Long employeeId, String payPeriod) {

		Employee employee = employeeRepository.findById(employeeId)
				.orElseThrow(() -> new RuntimeException("Employee not found with id: " + employeeId));

		if (payslipRepository.existsByEmployeeIdAndPayPeriod(employeeId, payPeriod)) {

			throw new RuntimeException(
					"Payroll already processed for employee " + employeeId + " for period " + payPeriod);
		}

		SalaryStructure salary = salaryStructureRepository.findByEmployeeId(employeeId)
				.orElseThrow(() -> new RuntimeException("Salary structure not found for employee: " + employeeId));

		LeaveBalance leaveBalance = leaveBalanceRepository.findByEmployeeId(employeeId)
				.orElseThrow(() -> new RuntimeException("Leave balance not found for employee: " + employeeId));

		BigDecimal grossSalary = salary.getBasicSalary().add(salary.getHra()).add(salary.getSpecialAllowance());

		BigDecimal netSalary = grossSalary.subtract(salary.getDeductions());

		// Create payslip
		Payslip payslip = new Payslip();

		payslip.setEmployee(employee);
		payslip.setPayPeriod(payPeriod);

		payslip.setBasicSalary(salary.getBasicSalary());
		payslip.setHra(salary.getHra());
		payslip.setSpecialAllowance(salary.getSpecialAllowance());

		payslip.setGrossSalary(grossSalary);
		payslip.setDeductions(salary.getDeductions());
		payslip.setNetSalary(netSalary);

		payslip.setClBalance(leaveBalance.getCasualLeave());

		payslip.setSlBalance(leaveBalance.getSickLeave());

		payslip.setElBalance(leaveBalance.getEarnedLeave());

		payslip.setStatus(PayslipStatus.GENERATED);
		payslip.setGeneratedDate(LocalDate.now());

		Payslip savedPayslip = payslipRepository.save(payslip);

		String pdfPath = payslipPdfService.generatePayslipPdf(savedPayslip);

		savedPayslip.setPdfPath(pdfPath);

		payslipRepository.save(savedPayslip);
		boolean emailSent = emailService.sendPayslipEmail(savedPayslip);

		EmailLog emailLog = new EmailLog();

		emailLog.setPayslip(savedPayslip);
		emailLog.setEmail(savedPayslip.getEmployee().getEmail());
		emailLog.setSentAt(LocalDateTime.now());

		if (emailSent) {
			emailLog.setStatus(EmailStatus.SENT);
		} else {
			emailLog.setStatus(EmailStatus.FAILED);
			emailLog.setErrorMessage("Failed to send payslip email");
		}

		emailLogRepository.save(emailLog);

		return new PayrollResponse(employee.getId(), employee.getEmployeeCode(), employee.getName(),
				employee.getDepartment(), employee.getDesignation(), payPeriod, salary.getBasicSalary(),
				salary.getHra(), salary.getSpecialAllowance(), grossSalary, salary.getDeductions(), netSalary,
				leaveBalance.getCasualLeave(), leaveBalance.getSickLeave(), leaveBalance.getEarnedLeave());
	}

	@Override
	public PayrollResponse getPayroll(Long employeeId, String payPeriod) {

		return processPayroll(employeeId, payPeriod);
	}
}