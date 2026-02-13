package com.Kiba.QuizService.controller;

import com.Kiba.QuizService.entity.Student;
import com.Kiba.QuizService.repository.StudentRepository;
import com.Kiba.QuizService.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    @PostMapping()
    public void addStudent(@RequestBody Student std){
        studentService.addStudent(std);
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id){
        return studentService.getStudent(id);
    }
}
