package com.hrm.payroll.service.impl;

import com.hrm.payroll.entity.Payslip;
import com.hrm.payroll.service.PayslipPdfService;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Table;
import com.lowagie.text.Cell;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;

@Service
public class PayslipPdfServiceImpl implements PayslipPdfService {

	@Override
	public String generatePayslipPdf(Payslip payslip) {


		try {

			String directory = "payslips";

			File folder = new File(directory);

			if (!folder.exists()) {
				folder.mkdirs();
			}

			String fileName = "payslip_" + payslip.getEmployee().getEmployeeCode() + "_" + payslip.getPayPeriod()
					+ ".pdf";

			String filePath = directory + File.separator + fileName;
			System.out.println(
					"GENERATING PDF FOR: " + payslip.getEmployee().getEmployeeCode() + " - " + payslip.getPayPeriod());
			Document document = new Document();

			PdfWriter.getInstance(document, new FileOutputStream(filePath));

			document.open();

			document.add(new Paragraph("HRM PAYROLL - PAYSLIP"));

			document.add(new Paragraph("Pay Period: " + payslip.getPayPeriod()));

			document.add(new Paragraph("Employee Code: " + payslip.getEmployee().getEmployeeCode()));

			document.add(new Paragraph("Employee Name: " + payslip.getEmployee().getName()));

			document.add(new Paragraph(" "));

			Table table = new Table(2);

			table.addCell(new Cell("Component"));
			table.addCell(new Cell("Amount"));

			table.addCell(new Cell("Basic Salary"));
			table.addCell(new Cell(payslip.getBasicSalary().toString()));

			table.addCell(new Cell("HRA"));
			table.addCell(new Cell(payslip.getHra().toString()));

			table.addCell(new Cell("Special Allowance"));
			table.addCell(new Cell(payslip.getSpecialAllowance().toString()));

			table.addCell(new Cell("Gross Salary"));
			table.addCell(new Cell(payslip.getGrossSalary().toString()));

			table.addCell(new Cell("Deductions"));
			table.addCell(new Cell(payslip.getDeductions().toString()));

			table.addCell(new Cell("Net Salary"));
			table.addCell(new Cell(payslip.getNetSalary().toString()));

			document.add(table);

			document.add(new Paragraph(" "));

			document.add(new Paragraph("Leave Balance"));

			document.add(new Paragraph("CL: " + payslip.getClBalance()));

			document.add(new Paragraph("SL: " + payslip.getSlBalance()));

			document.add(new Paragraph("EL: " + payslip.getElBalance()));

			document.close();
			
			return filePath;

		} catch (Exception e) {

			throw new RuntimeException("Failed to generate payslip PDF", e);
		}
	}
}