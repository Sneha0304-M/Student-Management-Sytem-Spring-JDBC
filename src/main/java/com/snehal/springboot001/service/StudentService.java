package com.snehal.springboot001.service;


import com.snehal.springboot001.model.Student;
import com.snehal.springboot001.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class StudentService {
    private StudentRepository studentRepository;

    public int addStudent(Student student){
        return studentRepository.addStudent(student);
    }
    public int updateStudent(Student student){
        return studentRepository.updateStudent(student);
    }
    public int deleteStudent(int id){
        return studentRepository.deleteStudent(id);
    }
    public Student findById(int id){
        return studentRepository.findById(id);
    }
    public List<Student>findAll(){
        return studentRepository.findAll();
    }
}
