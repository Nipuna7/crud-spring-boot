package com.example.exam_crud.service;

import com.example.exam_crud.model.Employee;
import com.example.exam_crud.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepo employeeRepo;

    @Autowired
    public EmployeeService(EmployeeRepo employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

// get all employees
    public List<Employee> getAllEmployees() {
        return employeeRepo.findAll();
    }

//    get employee by id
    public Employee getEmployeeById(Long id) {
        Optional<Employee> employee = employeeRepo.findById(id);
        return employee.get();
    }

//    find employeeByEmail
    public Employee getEmployeeByEmail(String email) {
        return employeeRepo.findByEmail(email);
    }

//    create employee
    public Employee createEmployee(Employee employee) {

        Employee existEmployee = getEmployeeByEmail(employee.getEmail());
        if( existEmployee != null) {
            throw  new RuntimeException("Already employee registered using this email");
        }
        return employeeRepo.save(employee);

    }

//    delete user
    public Employee deleteEmployee(Long id) {
        Optional<Employee> existEmployee = employeeRepo.findById(id);
        if (existEmployee.isEmpty()) {
            throw new RuntimeException("No employee found");
        }
        Employee result = existEmployee.get();
        employeeRepo.delete(result);
        return result;
    }

//    update employee
    public Employee updateEmployee(Long id,Employee employee) {
        Employee existEmployee = getEmployeeById(id);
        if (existEmployee == null) {
            throw new RuntimeException("No employee found");
        }
        if (employee.getUsername() != null) {
            existEmployee.setUsername(employee.getUsername());
        }
        if (employee.getEmail() != null) {
            existEmployee.setEmail(employee.getEmail());
        }
        return employeeRepo.save(existEmployee);
    }
}
