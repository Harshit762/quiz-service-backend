package com.quizserver.entities;

import com.fasterxml.jackson.annotation.*;
import jakarta.persistence.*;

@Entity
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Answer {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String providedAnswer;

        private String longAnswer;

        @ManyToOne
        @JoinColumn(name = "question_id", nullable = false)
        @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
      //  @JsonBackReference
        private Question question;

        @ManyToOne
        @JoinColumn(name = "submission_id", nullable = false)
        @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
       // @JsonBackReference
        private Submission submission;

        public Answer() {}

        // Getters & Setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getProvidedAnswer() { return providedAnswer; }
        public void setProvidedAnswer(String providedAnswer) { this.providedAnswer = providedAnswer; }

        public String getLongAnswer() { return longAnswer; }
        public void setLongAnswer(String longAnswer) { this.longAnswer = longAnswer; }

        public Question getQuestion() { return question; }
        public void setQuestion(Question question) { this.question = question; }

        public Submission getSubmission() { return submission; }
        public void setSubmission(Submission submission) { this.submission = submission; }
        @Transient   // not a DB column
        public Long getQuestionId() {
                return (question != null) ? question.getId() : null;
        }

        @Transient
        public Long getSubmissionId() {
                return (submission != null) ? submission.getId() : null;
        }
}
