package com.example.employeeapi.dto;


import com.example.employee_api.model.Department;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;



public record EmployeeRequest(

    @NotBlank(message = "Employee name is required")
    String name,
//
//    @NotBlank(message = "Department is required")
//    String department,
    
    @NotNull(message = "Department ID is required")
    Integer departmentId,

    @Positive(message = "Salary must be greater than zero")
    double salary

) {

	public String getName() {
		// TODO Auto-generated method stub
		return null;
	}

	public Department getDepartment() {
		// TODO Auto-generated method stub
		return null;
	}

	public double getSalary() {
		// TODO Auto-generated method stub
		return 0;
	}
	
}