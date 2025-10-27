package com.example.crudapplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.crudapplication.dao.EmployeeDAO;
import com.example.crudapplication.entity.Employee;

@Service
public class EmployeeServiceImplementation implements EmployeeService {

    final private EmployeeDAO em;

    @Autowired
    public EmployeeServiceImplementation(final EmployeeDAO em) {this.em = em;}

    @Override
    public List<Employee> findAll() {
        return this.em.findAll();
    }

    @Override
    public Employee getEmployee(final Integer id) {
        return this.em.getEmployee(id);
    }

    @Override
    @Transactional
    public Employee addEmployee(final Employee employee) {
        return this.em.addEmployee(employee);
    }

    @Override
    @Transactional
    public void deleteEmployee(final int id) {
        this.em.deleteEmployee(id);
    }

}
