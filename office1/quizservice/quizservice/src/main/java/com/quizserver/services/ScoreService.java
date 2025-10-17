package com.quizserver.services;

import com.quizserver.Dto.ScoreDto;

public interface ScoreService {
    ScoreDto calculateScore(Long submissionId);
}

