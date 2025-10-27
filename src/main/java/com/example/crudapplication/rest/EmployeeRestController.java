package com.example.crudapplication.rest;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.crudapplication.entity.Employee;
import com.example.crudapplication.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    private final EmployeeService es;
    private final ObjectMapper om;

    @Autowired
    public EmployeeRestController(final EmployeeService es, final ObjectMapper om){
        this.es = es;
        this.om = om;
    }

    @GetMapping("/employees")
    public List<Employee> findAll(){
        return this.es.findAll();
    }

    @GetMapping("/employees/{id}")
    public Employee getEmployee(@PathVariable("id") final Integer id){

        final Employee emp = this.es.getEmployee(id);

        if(emp == null){
            throw new RuntimeException("Employee id not found!");
        }

        return emp;
    }

    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody final Employee employee){

        employee.setId(0);
        return this.es.addEmployee(employee);
    }

    // put sve mijenjae ne samo jedno polje koje zelimo
    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody final  Employee employee){
        return this.es.addEmployee(employee);
    }


    @DeleteMapping("/employees/{id}")
    public void deleteEmployee(@PathVariable("id") final int id){

        final Employee emp = this.es.getEmployee(id);

        if(emp == null){
            throw new RuntimeException("No employee with that id! ID: " + id);
        }
        this.es.deleteEmployee(id);
    }

    // patch samo update jedan specificni cell u tablici
    @PatchMapping("/employees/{id}")
    public Employee patchEmployee(@RequestBody final Map<String, Object> patchPayload, @PathVariable("id") final int id){
        final Employee tempEmployee = this.es.getEmployee(id);

        if(tempEmployee == null){
            throw new RuntimeException("Id not found!");
        }
        if(patchPayload.containsKey("id")){
            throw new RuntimeException("Employee Id not allowed in request body!");
        }

        final Employee patchedEmployee = this.apply(patchPayload, tempEmployee);
        return this.es.addEmployee(patchedEmployee);

    }

    private Employee apply(final Map<String, Object> patchPayload, final Employee tempEmployee) {

        // convert employee object to JSON
        final ObjectNode employeeNode = this.om.convertValue(tempEmployee, ObjectNode.class);

        // convert patchPayload map to JSON
        final ObjectNode patchNode = this.om.convertValue(patchPayload, ObjectNode.class);

        // merge the patch updates
        employeeNode.setAll(patchNode);

        return this.om.convertValue(employeeNode, Employee.class);

    }

}
