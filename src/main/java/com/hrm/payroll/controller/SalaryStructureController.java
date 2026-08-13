package com.hrm.payroll.controller;

import com.hrm.payroll.dto.SalaryStructureRequest;
import com.hrm.payroll.dto.SalaryStructureResponse;
import com.hrm.payroll.service.SalaryStructureService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salaries")
@RequiredArgsConstructor
public class SalaryStructureController {

	private final SalaryStructureService salaryStructureService;

	@PostMapping
	public ResponseEntity<SalaryStructureResponse> createSalaryStructure(
			@Valid @RequestBody SalaryStructureRequest request) {

		return ResponseEntity.status(HttpStatus.CREATED).body(salaryStructureService.createSalaryStructure(request));
	}

	@GetMapping
	public ResponseEntity<List<SalaryStructureResponse>> getAllSalaryStructures() {

		return ResponseEntity.ok(salaryStructureService.getAllSalaryStructures());
	}

	@GetMapping("/{id}")
	public ResponseEntity<SalaryStructureResponse> getSalaryStructureById(@PathVariable Long id) {

		return ResponseEntity.ok(salaryStructureService.getSalaryStructureById(id));
	}

	@GetMapping("/employee/{employeeId}")
	public ResponseEntity<SalaryStructureResponse> getSalaryStructureByEmployeeId(@PathVariable Long employeeId) {

		return ResponseEntity.ok(salaryStructureService.getSalaryStructureByEmployeeId(employeeId));
	}

	@PutMapping("/{id}")
	public ResponseEntity<SalaryStructureResponse> updateSalaryStructure(@PathVariable Long id,
			@Valid @RequestBody SalaryStructureRequest request) {

		return ResponseEntity.ok(salaryStructureService.updateSalaryStructure(id, request));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteSalaryStructure(@PathVariable Long id) {

		salaryStructureService.deleteSalaryStructure(id);

		return ResponseEntity.noContent().build();
	}
}