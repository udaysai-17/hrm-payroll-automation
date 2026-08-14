package com.hrm.payroll.config;

import com.hrm.payroll.service.CustomUserDetailsService;
import lombok.RequiredArgsConstructor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import com.hrm.payroll.security.JwtAuthenticationFilter;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

	private final CustomUserDetailsService userDetailsService;
	private final JwtAuthenticationFilter jwtAuthenticationFilter;

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {

		return configuration.getAuthenticationManager();
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable())

				.cors(cors -> cors.configurationSource(corsConfigurationSource()))

				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

				.userDetailsService(userDetailsService)

				.authorizeHttpRequests(auth -> auth

						// Login
						.requestMatchers("/api/auth/**").permitAll()

						// HR-only APIs
						.requestMatchers("/api/employees/**", "/api/payroll/**", "/api/salaries/**").hasRole("HR")

						// Leave - Employee + HR can apply
						.requestMatchers(HttpMethod.POST, "/api/leaves").hasAnyRole("HR", "EMPLOYEE")

						// Employee + HR can view employee leaves
						.requestMatchers(HttpMethod.GET, "/api/leaves/employee/**").hasAnyRole("HR", "EMPLOYEE")

						// Only HR can view all leaves
						.requestMatchers(HttpMethod.GET, "/api/leaves").hasRole("HR")

						// Only HR can approve
						.requestMatchers(HttpMethod.PUT, "/api/leaves/*/approve").hasRole("HR")

						// Only HR can reject
						.requestMatchers(HttpMethod.PUT, "/api/leaves/*/reject").hasRole("HR")

						// Get individual leave
						.requestMatchers(HttpMethod.GET, "/api/leaves/**").hasAnyRole("HR", "EMPLOYEE")

						// Everything else
						.anyRequest().authenticated())

				.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}

	@Bean
	public CorsConfigurationSource corsConfigurationSource() {

		CorsConfiguration configuration = new CorsConfiguration();

		configuration.setAllowedOrigins(List.of("http://localhost:5173"));

		configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));

		configuration.setAllowedHeaders(List.of("*"));

		configuration.setAllowCredentials(true);

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();

		source.registerCorsConfiguration("/**", configuration);

		return source;
	}
}