package com.hrm.payroll.service;

import com.hrm.payroll.dto.UserRequest;
import com.hrm.payroll.entity.Employee;
import com.hrm.payroll.entity.User;
import com.hrm.payroll.repository.EmployeeRepository;
import com.hrm.payroll.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepository userRepository;
	private final EmployeeRepository employeeRepository;
	private final PasswordEncoder passwordEncoder;

	public User createUser(UserRequest request) {

		if (userRepository.existsByUsername(request.getUsername())) {
			throw new RuntimeException("Username already exists");
		}

		User user = new User();

		user.setUsername(request.getUsername());

		user.setPassword(passwordEncoder.encode(request.getPassword()));

		user.setRole(request.getRole());

		User savedUser = userRepository.save(user);

		if (request.getEmployeeId() != null) {

			Employee employee = employeeRepository.findById(request.getEmployeeId())
					.orElseThrow(() -> new RuntimeException("Employee not found"));

			employee.setUser(savedUser);

			employeeRepository.save(employee);
		}

		return savedUser;
	}
}