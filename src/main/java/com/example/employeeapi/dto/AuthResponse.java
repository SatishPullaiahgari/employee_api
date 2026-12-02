package com.example.employeeapi.dto;

public record AuthResponse(
	    String token,
	    String tokenType,
	    String username,
	    String role
	) {}
