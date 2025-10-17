package com.quizserver.entities;

import com.fasterxml.jackson.annotation.*;
import com.quizserver.enums.QuestionType;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"quiz_id", "text"})
        }
)
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
public class Question {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String text;

        @Enumerated(EnumType.STRING)
        private QuestionType type;


        private List<String> options = new ArrayList<>();
        private String correctAnswer;
        private String longAnswer;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "quiz_id", nullable = false)
        @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
       // @JsonBackReference
        private Quiz quiz;

        @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true)
       // @JsonManagedReference
        private List<Answer> answers = new ArrayList<>();

        public Question() {}

        public Question(String text, QuestionType type, List<String> options, String correctAnswer, String longAnswer) {
                this.text = text;
                this.type = type;
                this.options = options;
                this.correctAnswer = correctAnswer;
                this.longAnswer = longAnswer;
        }


        public Long getId() {
                return id;
        }

        public void setId(Long id) {
                this.id = id;
        }

        public String getText() {
                return text;
        }

        public void setText(String text) {
                this.text = text;
        }

        public QuestionType getType() {
                return type;
        }

        public void setType(QuestionType type) {
                this.type = type;
        }

        public List<String> getOptions() {
                return options;
        }

        public void setOptions(List<String> options) {
                this.options = options;
        }

        public String getCorrectAnswer() {
                return correctAnswer;
        }

        public void setCorrectAnswer(String correctAnswer) {
                this.correctAnswer = correctAnswer;
        }

        public String getLongAnswer() {
                return longAnswer;
        }

        public void setLongAnswer(String longAnswer) {
                this.longAnswer = longAnswer;
        }

        public Quiz getQuiz() {
                return quiz;
        }

        public void setQuiz(Quiz quiz) {
                this.quiz = quiz;
        }
        public void setAnswers(List<Answer> answers) {
                this.answers = answers;
                if (answers != null) {
                        answers.forEach(a -> a.setQuestion(this));
                }
        }

        // ---------- Helper Methods ----------

        public void addAnswer(Answer answer) {
                answers.add(answer);
                answer.setQuestion(this);
        }

        public void removeAnswer(Answer answer) {
                answers.remove(answer);
                answer.setQuestion(null);
        }
}




