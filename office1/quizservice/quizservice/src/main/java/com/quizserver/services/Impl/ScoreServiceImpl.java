package com.quizserver.services.Impl;

import com.quizserver.Dto.ScoreDto;
import com.quizserver.entities.Answer;
import com.quizserver.entities.Question;
import com.quizserver.entities.Submission;
import com.quizserver.enums.QuestionType;
import com.quizserver.repositories.SubmissionRepository;
import com.quizserver.services.ScoreService;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@Service
public class ScoreServiceImpl implements ScoreService {

    private final SubmissionRepository submissionRepository;

    public ScoreServiceImpl(SubmissionRepository submissionRepository) {
        this.submissionRepository = submissionRepository;
    }

    @Override
    public ScoreDto calculateScore(Long submissionId) {
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new RuntimeException("Submission not found"));

        int totalScore = 0;

        for (Answer ans : submission.getAnswers()) {
            Question q = ans.getQuestion();

            if (q.getType() == QuestionType.MCQ_SINGLE) {
                if (ans.getProvidedAnswer() != null && ans.getProvidedAnswer().equals(q.getCorrectAnswer())) {
                    totalScore += 5;
                }
            } else if (q.getType() == QuestionType.MCQ_MULTIPLE) {
                Set<String> correctSet = new HashSet<>(Arrays.asList(q.getCorrectAnswer().split(",")));
                Set<String> userSet = new HashSet<>(Arrays.asList(ans.getProvidedAnswer().split(",")));

                if (userSet.equals(correctSet)) {
                    totalScore += 4; // full marks
                } else {
                    int matched = 0;
                    for (String u : userSet) {
                        if (correctSet.contains(u)) matched++;
                    }
                    totalScore += matched; // partial marks
                }
            } else if (q.getType() == QuestionType.SUBJECTIVE) {
                String response = ans.getLongAnswer() != null ? ans.getLongAnswer() : "";
                int wordCount = response.trim().split("\\s+").length;
                boolean relevant = response.toLowerCase().contains(q.getLongAnswer().toLowerCase());

                if (wordCount > 200) {
                    totalScore += relevant ? 4 : 1;
                } else {
                    totalScore += relevant ? 2 : 1;
                }
            }
        }

        // Return the ScoreDto after calculating totalScore for all answers
        return new ScoreDto(submission.getId(), submission.getQuiz().getId(), submission.getUserId(), totalScore);
    }
}
