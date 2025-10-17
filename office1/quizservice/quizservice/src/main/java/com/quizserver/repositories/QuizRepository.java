package com.quizserver.repositories;
import com.quizserver.entities.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface QuizRepository extends JpaRepository<Quiz, Long> {


}
