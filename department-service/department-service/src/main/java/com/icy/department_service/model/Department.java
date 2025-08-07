package com.icy.department_service.model;

import java.util.ArrayList;
import java.util.List;

public class Department {
    private int id;
    private String name;
    private String description;


    private List<Employee> employee = new ArrayList<Employee>();


    public Department() {
    }

    public Department(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public Department(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public Department(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public List<Employee> getEmployee() {
        return employee;
    }

    public void setEmployee(List<Employee> employee) {
        this.employee = employee;
    }
}
