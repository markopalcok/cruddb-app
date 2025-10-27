package com.example.crudapplication.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.example.crudapplication.entity.Student;

@RepositoryRestResource(path = "studenti")
public interface StudentRepository extends JpaRepository<Student, Integer> {}

