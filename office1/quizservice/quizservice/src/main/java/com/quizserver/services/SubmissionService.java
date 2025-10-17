package com.quizserver.services;

import com.quizserver.Dto.SubmissionDto;
import com.quizserver.entities.Submission;

import java.util.List;

public interface SubmissionService {
    SubmissionDto create(Submission submission);
    List<SubmissionDto> getAll();
    SubmissionDto getById(Long id);
    SubmissionDto deleteById(Long id);
    SubmissionDto deleteAll();
}
