package com.example.RestApi.service.impl;

import com.example.RestApi.config.MapperConfig;
import com.example.RestApi.dto.AddStudentRequestDto;
import com.example.RestApi.dto.StudentDto;
import com.example.RestApi.entity.Student;
import com.example.RestApi.repository.StudentRepository;
import com.example.RestApi.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students=studentRepository.findAll();
        List<StudentDto> studentDtoList=students
                .stream()
                .map(student -> new StudentDto(student.getId(), student.getName(), student.getEmail()))
                .toList();
        return studentDtoList;
    }

    @Override
    public StudentDto getStudentById(int id) {
        Student student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found with id "+id));
        StudentDto studentDto=modelMapper.map(student, StudentDto.class);
        return studentDto;
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent=modelMapper.map(addStudentRequestDto, Student.class);
        Student student=studentRepository.save(newStudent);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public void deleteStudentById(int id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("Student not found with id:"+id);
        }
        else {
            studentRepository.deleteById(id);
        }
    }

    @Override
    public StudentDto updateStudentById(int id, AddStudentRequestDto addStudentRequestDto) {
        Student student=studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found with id "+id));
        modelMapper.map(addStudentRequestDto, student);
        student=studentRepository.save(student);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudentById(int id, Map<String, Object> updates) {
        Student student=studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found with id "+id));

        updates.forEach((field, value) -> {
            switch (field){
                case "name":
                    student.setName((String) value);
                    break;

                case "email":
                    student.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("No such field:"+field);
            }
        });
        Student newStudent=studentRepository.save(student);
        return modelMapper.map(newStudent, StudentDto.class);
    }
}
