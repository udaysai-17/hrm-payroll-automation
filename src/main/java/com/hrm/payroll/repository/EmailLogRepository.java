package com.hrm.payroll.repository;

import com.hrm.payroll.entity.EmailLog;
import com.hrm.payroll.enums.EmailStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmailLogRepository extends JpaRepository<EmailLog, Long> {

	List<EmailLog> findByPayslipId(Long payslipId);

	List<EmailLog> findByStatus(EmailStatus status);
}