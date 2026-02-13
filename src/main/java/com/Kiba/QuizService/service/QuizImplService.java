package com.Kiba.QuizService.service;

import com.Kiba.QuizService.entity.Quiz;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface QuizImplService {
     void add(Quiz quiz);

     Quiz get(Long id);

     List<Quiz> getAll() ;
}
