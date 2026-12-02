package com.example.employee_api.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.example.employee_api.model.Department;
import com.example.employee_api.model.Employee;
import com.example.employee_api.repository.DepartmentRepository;
import com.example.employee_api.repository.EmployeeRepository;
import com.example.employeeapi.dto.EmployeeRequest;
import com.example.employeeapi.dto.EmployeeResponse;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    
    private static final Logger logger =
            LoggerFactory.getLogger(EmployeeServiceImpl.class);

    public EmployeeServiceImpl(EmployeeRepository employeeRepository,
                               DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeResponse> getAllEmployees() {
        return employeeRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponse getEmployeeById(int id) {
        return employeeRepository.findById(id).map(this::toResponse).orElse(null);
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest request) {
    	  logger.warn("Creating employee: {}", request.name());
        Employee employee = new Employee();
        applyRequest(employee, request);
        

        return toResponse(employeeRepository.save(employee));
    }

    @Override
    public EmployeeResponse updateEmployee(int id, EmployeeRequest request) {
        return employeeRepository.findById(id).map(employee -> {
            applyRequest(employee, request);
            return toResponse(employeeRepository.save(employee));
        }).orElse(null);
    }

    @Override
    public void deleteEmployee(int id) {
        employeeRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EmployeeResponse> getEmployees(Pageable pageable) {
        return employeeRepository.findAll(pageable).map(this::toResponse);
    }

    private void applyRequest(Employee employee, EmployeeRequest request) {
        employee.setName(request.name());
        Department department = departmentRepository.findById(request.departmentId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Department not found: " + request.departmentId()));
        employee.setDepartment(department);
        employee.setSalary(request.salary());
    }

    private EmployeeResponse toResponse(Employee employee) {
        String departmentName = employee.getDepartment() == null
                ? null
                : employee.getDepartment().getName();
        return new EmployeeResponse(employee.getId(), employee.getName(),
                departmentName, employee.getSalary());
    }
}
