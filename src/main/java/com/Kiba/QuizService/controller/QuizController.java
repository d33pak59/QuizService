package com.Kiba.QuizService.controller;
import com.Kiba.QuizService.entity.Quiz;
import com.Kiba.QuizService.service.QuizImplService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/quiz")
public class QuizController {
    private final QuizImplService quizImplService;

    @PostMapping
    public void addQuiz(@RequestBody Quiz quiz){
        quizImplService.add(quiz);
    }

    @GetMapping("/{id}")
    public Quiz get(@PathVariable Long id){
        return quizImplService.get(id);
    }

    @GetMapping
    public List<Quiz> getAll(){
        return quizImplService.getAll();
    }
}
