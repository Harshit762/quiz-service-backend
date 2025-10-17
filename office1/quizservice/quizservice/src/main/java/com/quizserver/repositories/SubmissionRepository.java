package com.quizserver.repositories;
import com.quizserver.entities.Submission;
import org.springframework.data.jpa.repository.JpaRepository;

    public interface SubmissionRepository extends JpaRepository<Submission, Long> {
        int countByUserIdAndQuizId(Long userId, Long quizId);
    }


