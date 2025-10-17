package com.quizserver.aspects;

import com.quizserver.entities.Submission;
import com.quizserver.repositories.SubmissionRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class QuizAttemptAspect {

    private final SubmissionRepository submissionRepository;

    public QuizAttemptAspect(SubmissionRepository submissionRepository) {
        this.submissionRepository = submissionRepository;
    }

    @Before("@annotation(com.quizserver.aspects.LimitQuizAttempts) && args(submission,..)")
    public void checkQuizAttempts(JoinPoint jp, Submission submission) {
        if (submission == null || submission.getUserId() == null || submission.getQuiz() == null || submission.getQuiz().getId() == null)
            return;

        int attempts = submissionRepository.countByUserIdAndQuizId(submission.getUserId(), submission.getQuiz().getId());
        if (attempts >= 2) {
            throw new AttemptLimitExceededException("You have already attempted this quiz 2 times.");
        }
    }
}

