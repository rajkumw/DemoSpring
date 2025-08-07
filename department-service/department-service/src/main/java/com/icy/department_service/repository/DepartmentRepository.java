package com.icy.department_service.repository;

import com.icy.department_service.model.Department;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Repository
public class DepartmentRepository {

    private List<Department> departmentList = new ArrayList<Department>();

    public DepartmentRepository() {
        departmentList.add(new Department(1, "IT", "Information Technology"));
        departmentList.add(new Department(2, "HR", "Human Resources"));
        departmentList.add(new Department(3, "Finance", "Finance"));
    }

    public Department addDepartment(Department department) {
        departmentList.add(department);
        return department;
    }

    public List<Department> getDepartments() {
        return departmentList;
    }


    public Department getDepartmentById(int id) {
        return departmentList.stream()
                .filter(d -> d.getId() == id)
                .findFirst()
                .orElseThrow(() -> new  NoSuchElementException("Department not found for id"+id));
    }


    public Department findDepartmentById(int id) {
    return departmentList.stream().filter(d -> d.getId() == id).findFirst().orElse(null);
  }

  public List<Department> findAll() {
    return departmentList;
  }

}
