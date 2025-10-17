package com.quizserver.services;

import com.quizserver.Dto.QuizDto;
import com.quizserver.entities.Quiz;

import java.util.List;

public interface QuizService {
        QuizDto create(Quiz quiz);
        List<QuizDto> getAll();
        QuizDto getById(Long id);
        QuizDto deleteById(Long id);
        QuizDto deleteAll();
}

