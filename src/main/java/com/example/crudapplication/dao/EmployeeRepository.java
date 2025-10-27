package com.example.crudapplication.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.crudapplication.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
