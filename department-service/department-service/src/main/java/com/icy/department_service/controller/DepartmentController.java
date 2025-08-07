package com.icy.department_service.controller;

import com.icy.department_service.model.Department;
import com.icy.department_service.repository.DepartmentRepository;
import com.netflix.discovery.converters.Auto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    private static final Logger LOGGER = LoggerFactory.getLogger(DepartmentController.class);

    @Autowired
    private DepartmentRepository departmentRepository;

    @PostMapping("/addDepartment")
    public Department addDepartment(@RequestBody  Department department) {

        return departmentRepository.addDepartment(department);
    }

    @GetMapping("/")
    public List<Department> getDepartments() {

        return departmentRepository.getDepartments();
    }

    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable("id") int id) {

        try {
            return departmentRepository.getDepartmentById(id);
        } catch (NoSuchElementException e) {
            LOGGER.error("Department not found with id: {}", id);

            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Department not found");
        }
    }

}
