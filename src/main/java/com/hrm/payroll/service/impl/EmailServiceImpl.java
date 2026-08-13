package com.hrm.payroll.service.impl;

import com.hrm.payroll.entity.Payslip;
import com.hrm.payroll.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

import java.io.File;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

	private final JavaMailSender mailSender;

	@Override
	public boolean sendPayslipEmail(Payslip payslip) {

		try {

			MimeMessage message = mailSender.createMimeMessage();

			MimeMessageHelper helper = new MimeMessageHelper(message, true);

			String employeeEmail = payslip.getEmployee().getEmail();

			helper.setTo(employeeEmail);

			helper.setSubject("Payslip - " + payslip.getPayPeriod());

			helper.setText("Dear " + payslip.getEmployee().getName() + ",\n\n" + "Please find your payslip for "
					+ payslip.getPayPeriod() + " attached.\n\n" + "Regards,\n" + "HRM Payroll");

			File pdfFile = new File(payslip.getPdfPath());

			FileSystemResource attachment = new FileSystemResource(pdfFile);

			helper.addAttachment(pdfFile.getName(), attachment);

			

			mailSender.send(message);

			

			return true;

		} catch (Exception e) {

			
			e.printStackTrace();

			return false;
		}
	}
}