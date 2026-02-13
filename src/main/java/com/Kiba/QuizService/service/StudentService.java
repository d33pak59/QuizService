package com.Kiba.QuizService.service;
import com.Kiba.QuizService.entity.Student;
import com.Kiba.QuizService.repository.StudentRepository;
import jakarta.ws.rs.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public  void addStudent(Student std) {
        studentRepository.save(std);

    }

    public  Student getStudent(Long id) {
        return studentRepository.findById(id).orElseThrow(()->new NotFoundException("Student Not Found"));
    }
}
