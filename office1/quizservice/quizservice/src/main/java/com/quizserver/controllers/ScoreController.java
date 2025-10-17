package com.quizserver.controllers;

import com.quizserver.Dto.ScoreDto;
import com.quizserver.services.ScoreService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/scores")
public class ScoreController {

    private final ScoreService scoreService;

    public ScoreController(ScoreService scoreService) {
        this.scoreService = scoreService;
    }

    @GetMapping("/submission/{submissionId}")
    public ScoreDto getScore(@PathVariable Long submissionId) {
        return scoreService.calculateScore(submissionId);
    }
}

