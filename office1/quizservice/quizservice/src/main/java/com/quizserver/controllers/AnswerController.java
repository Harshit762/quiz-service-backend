package com.quizserver.controllers;

import com.quizserver.Dto.AnswerDto;
import com.quizserver.Dto.AnswerRequestDto;
import com.quizserver.entities.Answer;
import com.quizserver.services.AnswerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/answers")
public class AnswerController {

    private final AnswerService answerService;

    public AnswerController(AnswerService answerService) {
        this.answerService = answerService;
    }

    @PostMapping
    public AnswerDto create(@RequestBody AnswerRequestDto dto) {
        return answerService.createFromDto(dto);
    }

    @GetMapping
    public List<AnswerDto> getAll() {
        return answerService.getAll();
    }

    @GetMapping("/{id}")
    public AnswerDto getById(@PathVariable Long id) {
        return answerService.getById(id);
    }

    @DeleteMapping("/{id}")
    public AnswerDto deleteById(@PathVariable Long id) {
        return answerService.deleteById(id);
    }

    @DeleteMapping
    public AnswerDto deleteAll() {
        return answerService.deleteAll();
    }
}
