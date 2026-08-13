package com.hrm.payroll.service;

import com.hrm.payroll.entity.Payslip;

public interface EmailService {

    boolean sendPayslipEmail(Payslip payslip);
}