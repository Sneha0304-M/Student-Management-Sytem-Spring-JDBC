package com.snehal.springboot001.controller;


import com.snehal.springboot001.model.Student;
import com.snehal.springboot001.service.StudentService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/students")
public class StudentController {

    private StudentService studentService;

    //Add Student
    @PostMapping
    public ResponseEntity<Integer> addStudent(@RequestBody Student student) {
        return ResponseEntity.ok().body(studentService.addStudent(student));
    }
    @PutMapping
    public ResponseEntity<Integer>updateStudent(@RequestBody Student student){
        return ResponseEntity.ok().body(studentService.updateStudent(student));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Integer>deleteStudent(@PathVariable int id){
        return ResponseEntity.ok().body(studentService.deleteStudent(id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student>findById(@PathVariable int id){
     return ResponseEntity.ok().body(studentService.findById(id));
    }
    @GetMapping
    public ResponseEntity<List<Student>> findAll() {
        return ResponseEntity.ok().body(studentService.findAll());
    }




}
