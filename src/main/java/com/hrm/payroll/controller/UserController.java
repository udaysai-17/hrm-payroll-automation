package com.hrm.payroll.controller;

import com.hrm.payroll.dto.UserRequest;
import com.hrm.payroll.entity.User;
import com.hrm.payroll.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

	private final UserService userService;

	@PostMapping
	public User createUser(@RequestBody UserRequest request) {

		return userService.createUser(request);
	}
}