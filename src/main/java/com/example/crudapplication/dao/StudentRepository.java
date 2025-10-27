package com.example.crudapplication.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.crudapplication.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {}

