package com.example.crudapplication.service;

import java.util.List;

import com.example.crudapplication.entity.Employee;

public interface EmployeeService {

    List<Employee> findAll();

    Employee getEmployee(Integer id);

    Employee addEmployee(Employee employee);

    void deleteEmployee(int id);

}
