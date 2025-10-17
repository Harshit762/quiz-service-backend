package com.quizserver.services;

import com.quizserver.Dto.QuestionDto;
import com.quizserver.entities.Question;

import java.util.List;

public interface QuestionService {
    QuestionDto create(Question question);
    List<QuestionDto> getAll();
    QuestionDto getById(Long id);
    QuestionDto deleteById(Long id);
    QuestionDto deleteAll();
    List<QuestionDto> getByQuizId(Long quizId);

}

