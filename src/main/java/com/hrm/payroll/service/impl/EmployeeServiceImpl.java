package com.hrm.payroll.service.impl;

import com.hrm.payroll.dto.EmployeeRequest;
import com.hrm.payroll.dto.EmployeeResponse;
import com.hrm.payroll.entity.Employee;
import com.hrm.payroll.repository.EmployeeRepository;
import com.hrm.payroll.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

	private final EmployeeRepository employeeRepository;

	@Override
	public EmployeeResponse createEmployee(EmployeeRequest request) {

		if (employeeRepository.existsByEmployeeCode(request.getEmployeeCode())) {
			throw new RuntimeException("Employee code already exists");
		}

		if (employeeRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already exists");
		}

		Employee employee = new Employee();

		employee.setEmployeeCode(request.getEmployeeCode());
		employee.setName(request.getName());
		employee.setEmail(request.getEmail());
		employee.setDepartment(request.getDepartment());
		employee.setDesignation(request.getDesignation());

		Employee savedEmployee = employeeRepository.save(employee);

		return mapToResponse(savedEmployee);
	}

	@Override
	public List<EmployeeResponse> getAllEmployees() {

		return employeeRepository.findAll().stream().map(this::mapToResponse).toList();
	}

	@Override
	public EmployeeResponse getEmployeeById(Long id) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

		return mapToResponse(employee);
	}

	@Override
	public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

		employee.setName(request.getName());
		employee.setEmail(request.getEmail());
		employee.setDepartment(request.getDepartment());
		employee.setDesignation(request.getDesignation());

		Employee updatedEmployee = employeeRepository.save(employee);

		return mapToResponse(updatedEmployee);
	}

	@Override
	public void deleteEmployee(Long id) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

		employeeRepository.delete(employee);
	}

	private EmployeeResponse mapToResponse(Employee employee) {

		return new EmployeeResponse(employee.getId(), employee.getEmployeeCode(), employee.getName(),
				employee.getEmail(), employee.getDepartment(), employee.getDesignation());
	}
}