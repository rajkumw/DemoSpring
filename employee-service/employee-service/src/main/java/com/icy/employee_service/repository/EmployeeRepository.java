package com.icy.employee_service.repository;

import com.icy.employee_service.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Repository
public class EmployeeRepository {

    private List<Employee> employeeList = new ArrayList<>();

    public Employee addEmployee(Employee employee) {
        employeeList.add(employee);
        return employee;
    }

    public List<Employee> getEmployees() {
        return employeeList;
    }

    public Employee getEmployeeById(int id) {
        return employeeList.stream()
                .filter(e -> e.id() == id)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Employee not found with id: " + id));
    }

    public List<Employee> getEmployeesByDepartment(int id) {
        return employeeList.stream()
                .filter(e -> e.departmentId() == id)
                .toList();
    }
}