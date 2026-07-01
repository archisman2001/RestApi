package com.example.RestApi.service;

import com.example.RestApi.dto.AddStudentRequestDto;
import com.example.RestApi.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDto> getAllStudents();

    StudentDto getStudentById(int id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(int id);

    StudentDto updateStudentById(int id, AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudentById(int id, Map<String, Object> updates);
}
