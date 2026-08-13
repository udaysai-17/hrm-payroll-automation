package com.hrm.payroll.service;

import com.hrm.payroll.entity.Payslip;

public interface PayslipPdfService {

	String generatePayslipPdf(Payslip payslip);
}