package com.example.crudapplication.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.crudapplication.dao.EmployeeRepository;
import com.example.crudapplication.entity.Employee;

@Service
public class EmployeeServiceImplementation implements EmployeeService {

    final private EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeServiceImplementation(final EmployeeRepository employeeRepository) {

        this.employeeRepository = employeeRepository;

    }

    @Override
    public List<Employee> findAll() {
        return this.employeeRepository.findAll();
    }

    @Override
    public Employee getEmployee(final Integer id) {
        final Optional<Employee> result = this.employeeRepository.findById(id);
        Employee employee = null;

        if(result.isPresent()){
            employee = result.get();
        }
        else{
            throw new RuntimeException("Cant find id! - " + id);
        }

        return employee;
    }

    @Override
    @Transactional
    public Employee addEmployee(final Employee employee) {
        return this.employeeRepository.save(employee);
    }

    @Override
    @Transactional
    public void deleteEmployee(final int id) {
        this.employeeRepository.deleteById(id);
    }

}
