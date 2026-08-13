package com.hrm.payroll.service;

import com.hrm.payroll.dto.SalaryStructureRequest;
import com.hrm.payroll.dto.SalaryStructureResponse;

import java.util.List;

public interface SalaryStructureService {

	SalaryStructureResponse createSalaryStructure(SalaryStructureRequest request);

	List<SalaryStructureResponse> getAllSalaryStructures();

	SalaryStructureResponse getSalaryStructureById(Long id);

	SalaryStructureResponse getSalaryStructureByEmployeeId(Long employeeId);

	SalaryStructureResponse updateSalaryStructure(Long id, SalaryStructureRequest request);

	void deleteSalaryStructure(Long id);
}