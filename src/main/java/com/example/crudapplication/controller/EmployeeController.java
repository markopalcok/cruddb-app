package com.example.crudapplication.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.crudapplication.entity.Employee;
import com.example.crudapplication.service.EmployeeService;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(final EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/list")
    public String listEmployees(final Model model){

        final List<Employee> employee = this.employeeService.findAll();

        model.addAttribute("employees", employee);

        return "list-employees";

    }

    @GetMapping("/addEmployeeForm")
    public String addEmployeeForm(final Model model){

        Employee employee = new Employee();

        model.addAttribute("employee", employee);

        return "add-employee";
    }

}
