package com.example.MemeAstra.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.MemeAstra.model.Student;


public interface StudentRepository extends JpaRepository<Student, Long>{

}
