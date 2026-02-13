package com.Kiba.QuizService.service;

import com.Kiba.QuizService.entity.Question;
import com.Kiba.QuizService.entity.Quiz;
import com.Kiba.QuizService.repository.QuizRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuizImplServiceImpl implements QuizImplService{

    private final QuizRepository quizRepository;
    private final QuestionClient questionClient;
    @Override
    public void add(Quiz quiz) {
        quizRepository.save(quiz);
    }

    @Override
    public Quiz get(Long id) {

        Quiz quiz= quizRepository.findById(id).orElseThrow();
        quiz.setQuestions(questionClient.getQuestionByQuizId(quiz.getQuizId()));
        return quiz;
    }

    @Override
    public List<Quiz> getAll() {
        List<Quiz> quiz=quizRepository.findAll();
        quiz.forEach(v->v.setQuestions(questionClient.getQuestionByQuizId(v.getQuizId())));
        return quiz;
    }
}
