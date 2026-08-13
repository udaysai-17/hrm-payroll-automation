package com.hrm.payroll.repository;

import com.hrm.payroll.entity.Payslip;
import com.hrm.payroll.enums.PayslipStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PayslipRepository extends JpaRepository<Payslip, Long> {

	List<Payslip> findByEmployeeId(Long employeeId);

	Optional<Payslip> findByEmployeeIdAndPayPeriod(Long employeeId, String payPeriod);

	List<Payslip> findByStatus(PayslipStatus status);

	boolean existsByEmployeeIdAndPayPeriod(Long employeeId, String payPeriod);
}