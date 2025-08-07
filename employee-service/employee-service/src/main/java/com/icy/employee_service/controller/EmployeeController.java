package com.icy.employee_service.controller;

import com.icy.employee_service.model.Employee;
import com.icy.employee_service.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private static final Logger LOGGER = LoggerFactory.getLogger(EmployeeController.class);

    @Autowired
    EmployeeRepository employeeRepository;

    @PostMapping("/addEmployee")
git    public Employee addEmployee(@RequestBody Employee employee) {

        return employeeRepository.addEmployee(employee);
    }

    @GetMapping("/")
    public List<Employee> getEmployees() {

        return employeeRepository.getEmployees();
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable int id) {

        try {
            return employeeRepository.getEmployeeById(id);
        } catch (NoSuchElementException e) {
            LOGGER.error("Employee not found with id: {}", id);
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @GetMapping("/department/{id}")
    public List<Employee> getEmployeesByDepartment(@PathVariable int id) {
         return employeeRepository.getEmployeesByDepartment(id);
    }
}