package com.hrm.payroll.service;

import com.hrm.payroll.dto.AuthRequest;
import com.hrm.payroll.dto.AuthResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

	private final AuthenticationManager authenticationManager;
	private final JwtService jwtService;

	public AuthResponse login(AuthRequest request) {

		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

		String token = jwtService.generateToken(
				(org.springframework.security.core.userdetails.UserDetails) authentication.getPrincipal());

		String role = authentication.getAuthorities().iterator().next().getAuthority().replace("ROLE_", "");

		return new AuthResponse(token, request.getUsername(), role);
	}
}