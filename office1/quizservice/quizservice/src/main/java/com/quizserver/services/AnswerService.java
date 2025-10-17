package com.quizserver.services;

import com.quizserver.Dto.AnswerDto;
import com.quizserver.Dto.AnswerRequestDto;
import com.quizserver.entities.Answer;

import java.util.List;

public interface AnswerService {
    AnswerDto createFromDto(AnswerRequestDto dto);

    List<AnswerDto> getAll();
    AnswerDto getById(Long id);
    AnswerDto deleteById(Long id);
    AnswerDto deleteAll();
}
