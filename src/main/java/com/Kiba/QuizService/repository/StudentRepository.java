package com.Kiba.QuizService.repository;

import com.Kiba.QuizService.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {

}
