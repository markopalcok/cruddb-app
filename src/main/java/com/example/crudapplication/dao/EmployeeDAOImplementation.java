package com.example.crudapplication.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.crudapplication.entity.Employee;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@Repository
public class EmployeeDAOImplementation implements EmployeeDAO {

    //define field for entity manager, set up constructor injection
    private final EntityManager em;

    @Autowired
    public EmployeeDAOImplementation(final EntityManager em) {
        this.em = em;
    }

    @Override
    public List<Employee> findAll() {

        //create a query, execute and get result list, return result

        //final Query qa = this.em.createQuery("from emple", Employee.class); --> Koristimo Typed dosl da mozemo odbrati koji je tip i da ne moramo kasnije castati.
        final TypedQuery<Employee> q = this.em.createQuery("from Employee", Employee.class);

        //final List<Employee> employees = q.getResultList(); --> Nema smisla pisat kad je vec return type List od Employee-a
        return q.getResultList();

    }

    @Override
    public Employee getEmployee(final Integer id) {

        return this.em.find(Employee.class, id);

    }

    @Override
    public Employee addEmployee(final Employee employee) {
        return this.em.merge(employee);
    }

    @Override
    public void deleteEmployee(final int id) {

        final Employee removeEmployee = this.em.find(Employee.class, id);

        this.em.remove(removeEmployee);

    }

}
