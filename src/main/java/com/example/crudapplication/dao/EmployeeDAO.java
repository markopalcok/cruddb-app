package com.example.crudapplication.dao;

import java.util.List;

import com.example.crudapplication.entity.Employee;

public interface EmployeeDAO {

    List<Employee> findAll();

    Employee getEmployee(Integer id);

    Employee addEmployee(Employee employee);

    void deleteEmployee(int id);

}
