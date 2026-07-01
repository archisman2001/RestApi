package com.example.RestApi.repository;

import com.example.RestApi.dto.StudentDto;
import com.example.RestApi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
}
