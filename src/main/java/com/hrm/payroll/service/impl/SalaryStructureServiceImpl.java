package com.hrm.payroll.service.impl;

import com.hrm.payroll.dto.SalaryStructureRequest;
import com.hrm.payroll.dto.SalaryStructureResponse;
import com.hrm.payroll.entity.Employee;
import com.hrm.payroll.entity.SalaryHistory;
import com.hrm.payroll.entity.SalaryStructure;
import com.hrm.payroll.repository.EmployeeRepository;
import com.hrm.payroll.repository.SalaryHistoryRepository;
import com.hrm.payroll.repository.SalaryStructureRepository;
import com.hrm.payroll.service.SalaryStructureService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SalaryStructureServiceImpl implements SalaryStructureService {

	private final SalaryStructureRepository salaryStructureRepository;
	private final EmployeeRepository employeeRepository;
	private final SalaryHistoryRepository salaryHistoryRepository;

	@Override
	public SalaryStructureResponse createSalaryStructure(SalaryStructureRequest request) {

		Employee employee = employeeRepository.findById(request.getEmployeeId())
				.orElseThrow(() -> new RuntimeException("Employee not found with id: " + request.getEmployeeId()));

		if (salaryStructureRepository.existsByEmployeeId(request.getEmployeeId())) {

			throw new RuntimeException("Salary structure already exists for this employee");
		}

		SalaryStructure salary = new SalaryStructure();

		salary.setEmployee(employee);
		salary.setBasicSalary(request.getBasicSalary());
		salary.setHra(request.getHra());
		salary.setSpecialAllowance(request.getSpecialAllowance());
		salary.setDeductions(request.getDeductions());
		salary.setEffectiveFrom(request.getEffectiveFrom());

		SalaryStructure saved = salaryStructureRepository.save(salary);

		return mapToResponse(saved);
	}

	@Override
	public List<SalaryStructureResponse> getAllSalaryStructures() {

		return salaryStructureRepository.findAll().stream().map(this::mapToResponse).toList();
	}

	@Override
	public SalaryStructureResponse getSalaryStructureById(Long id) {

		SalaryStructure salary = salaryStructureRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Salary structure not found with id: " + id));

		return mapToResponse(salary);
	}

	@Override
	public SalaryStructureResponse getSalaryStructureByEmployeeId(Long employeeId) {

		SalaryStructure salary = salaryStructureRepository.findByEmployeeId(employeeId)
				.orElseThrow(() -> new RuntimeException("Salary structure not found for employee: " + employeeId));

		return mapToResponse(salary);
	}

	@Override
	public SalaryStructureResponse updateSalaryStructure(Long id, SalaryStructureRequest request) {

		SalaryStructure salary = salaryStructureRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Salary structure not found with id: " + id));

		Employee employee = employeeRepository.findById(request.getEmployeeId())
				.orElseThrow(() -> new RuntimeException("Employee not found with id: " + request.getEmployeeId()));

		// Save old salary structure to history
		SalaryHistory history = new SalaryHistory();

		history.setEmployee(salary.getEmployee());
		history.setBasicSalary(salary.getBasicSalary());
		history.setHra(salary.getHra());
		history.setSpecialAllowance(salary.getSpecialAllowance());
		history.setDeductions(salary.getDeductions());
		history.setEffectiveFrom(salary.getEffectiveFrom());
		history.setEffectiveTo(request.getEffectiveFrom());

		salaryHistoryRepository.save(history);

		// Update current salary structure
		salary.setEmployee(employee);
		salary.setBasicSalary(request.getBasicSalary());
		salary.setHra(request.getHra());
		salary.setSpecialAllowance(request.getSpecialAllowance());
		salary.setDeductions(request.getDeductions());
		salary.setEffectiveFrom(request.getEffectiveFrom());

		SalaryStructure updated = salaryStructureRepository.save(salary);

		return mapToResponse(updated);
	}

	@Override
	public void deleteSalaryStructure(Long id) {

		SalaryStructure salary = salaryStructureRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Salary structure not found with id: " + id));

		salaryStructureRepository.delete(salary);
	}

	private SalaryStructureResponse mapToResponse(SalaryStructure salary) {

		BigDecimal grossSalary = salary.getBasicSalary().add(salary.getHra()).add(salary.getSpecialAllowance());

		BigDecimal netSalary = grossSalary.subtract(salary.getDeductions());

		return new SalaryStructureResponse(salary.getId(), salary.getEmployee().getId(), salary.getEmployee().getName(),
				salary.getBasicSalary(), salary.getHra(), salary.getSpecialAllowance(), grossSalary,
				salary.getDeductions(), netSalary, salary.getEffectiveFrom());
	}
}