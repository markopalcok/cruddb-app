package com.example.crudapplication.controller;

import java.util.List;

import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
    public String listEmployees(final Model model) {

        final List<Employee> employee = this.employeeService.findAll();

        model.addAttribute("employees", employee);

        return "list-employees";

    }

    @GetMapping("/addEmployeeForm")
    public String addEmployeeForm(final Model model) {

        Employee employee = new Employee();

        model.addAttribute("employee", employee);

        return "add-employee";
    }

    @PostMapping("/processEmployeeForm")
    public String processEmployeeForm(@ModelAttribute("employee") Employee employee) {

        this.employeeService.save(employee);

        return "redirect:/employees/list";
    }

    @GetMapping("/updateEmployeeForm")
    public String updateEmployee(@RequestParam("id") final int id, final Model model){

        Employee employee = this.employeeService.findById(id);

        model.addAttribute("employee", employee);

        return "update-employee-form";

    }

    @GetMapping("deleteEmployee")
    public String deleteEmployee(@RequestParam("id")final int id){

        this.employeeService.deleteById(id);

        return "redirect:/employees/list";

    }


}
