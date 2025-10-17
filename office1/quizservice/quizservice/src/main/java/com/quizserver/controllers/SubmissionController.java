package com.quizserver.controllers;

import com.quizserver.Dto.SubmissionDto;
import com.quizserver.entities.Submission;
import com.quizserver.services.SubmissionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/submissions")
public class SubmissionController {

    private final SubmissionService submissionService;

    public SubmissionController(SubmissionService submissionService) {
        this.submissionService = submissionService;
    }

    @PostMapping
    public SubmissionDto create(@RequestBody Submission submission) {
        return submissionService.create(submission);
    }

    @GetMapping
    public List<SubmissionDto> getAll() {
        return submissionService.getAll();
    }

    @GetMapping("/{id}")
    public SubmissionDto getById(@PathVariable Long id) {
        return submissionService.getById(id);
    }

    @DeleteMapping("/{id}")
    public SubmissionDto deleteById(@PathVariable Long id) {
        return submissionService.deleteById(id);
    }

    @DeleteMapping
    public SubmissionDto deleteAll() {
        return submissionService.deleteAll();
    }
}
