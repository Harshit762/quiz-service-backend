package com.quizserver.entities;

import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Submission {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private Long userId;

        private LocalDateTime submittedAt;

        @ManyToOne
        @JoinColumn(name = "quiz_id", nullable = false)
        @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
        //@JsonBackReference
        private Quiz quiz;

        @OneToMany(mappedBy = "submission", cascade = CascadeType.ALL, orphanRemoval = true)
       // @JsonManagedReference
        private List<Answer> answers = new ArrayList<>();

        public Submission() {}

        public Submission(Long userId, LocalDateTime submittedAt, Quiz quiz) {
                this.userId = userId;
                this.submittedAt = submittedAt;
                this.quiz = quiz;
        }

        public void addAnswer(Answer answer) {
                answers.add(answer);
                answer.setSubmission(this);
        }

        public void removeAnswer(Answer answer) {
                answers.remove(answer);
                answer.setSubmission(null);
        }

        // Getters & Setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }

        public LocalDateTime getSubmittedAt() { return submittedAt; }
        public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }

        public Quiz getQuiz() { return quiz; }
        public void setQuiz(Quiz quiz) { this.quiz = quiz; }

        public List<Answer> getAnswers() { return answers; }
        public void setAnswers(List<Answer> answers) { this.answers = answers; }
}
