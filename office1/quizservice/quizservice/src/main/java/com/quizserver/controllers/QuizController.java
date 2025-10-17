package com.quizserver.controllers;

import com.quizserver.Dto.QuizDto;
import com.quizserver.entities.Quiz;
import com.quizserver.services.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quizzes")
public class QuizController {
   // @Autowired
    private   final QuizService quizService;

   public QuizController(QuizService quizService) {
      this.quizService = quizService;
   }

    @PostMapping
    public QuizDto create(@RequestBody Quiz quiz) {
        return quizService.create(quiz);
    }

    @GetMapping
    public List<QuizDto> getAll() {
        return quizService.getAll();
    }

    @GetMapping("/{id}")
    public QuizDto getById(@PathVariable Long id) {
        return quizService.getById(id);
    }

    @DeleteMapping("/{id}")
    public QuizDto deleteById(@PathVariable Long id) {
        return quizService.deleteById(id);
    }

    @DeleteMapping
    public QuizDto deleteAll() {
        return quizService.deleteAll();
    }
}




