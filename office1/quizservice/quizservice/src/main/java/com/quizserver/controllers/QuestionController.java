package com.quizserver.controllers;

import com.quizserver.Dto.QuestionDto;
import com.quizserver.entities.Question;
import com.quizserver.services.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping
    public QuestionDto create(@RequestBody Question question) {
        return questionService.create(question);
    }

    @GetMapping
    public List<QuestionDto> getAll() {
        return questionService.getAll();
    }

    @GetMapping("/{id}")
    public QuestionDto getById(@PathVariable Long id) {
        return questionService.getById(id);
    }

    @GetMapping("/quiz/{quizId}")
    public List<QuestionDto> getByQuizId(@PathVariable Long quizId) {
        return questionService.getByQuizId(quizId);
    }

    @DeleteMapping("/{id}")
    public QuestionDto deleteById(@PathVariable Long id) {
        return questionService.deleteById(id);
    }

    @DeleteMapping
    public QuestionDto deleteAll() {
        return questionService.deleteAll();
    }
}
