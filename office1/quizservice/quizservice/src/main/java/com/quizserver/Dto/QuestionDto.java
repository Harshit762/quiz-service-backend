package com.quizserver.Dto;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.quizserver.enums.QuestionType;

import java.util.List;
@JsonInclude(JsonInclude.Include.NON_NULL)
public class QuestionDto {

    private String status;
        private Long id;
        private String text;
        private QuestionType type; // MCQ_SINGLE, MCQ_MULTIPLE, SUBJECTIVE
        private List<String> options;
        private String CorrectAnswers;
        private String longAnswer;
        private Long quizId;

    public QuestionDto() {}

        public QuestionDto(String status,Long id, String text, QuestionType type, List<String> options, String CorrectAnswers, String longAnswer,Long quizId) {
            this.status = status;
            this.id = id;
            this.text = text;
            this.type = type;
            this.options = options;
            this.CorrectAnswers = CorrectAnswers;
            this.longAnswer = longAnswer;
            this.quizId = quizId;
        }

    public QuestionDto(String status, Long id, String text, QuestionType type, Long quizId) {
        this.status = status;
        this.id = id;
        this.text = text;
        this.type = type;
        this.quizId = quizId;


    }
    public QuestionDto(String status,Long id, String text, QuestionType type, List<String> options, String CorrectAnswers, String longAnswer) {
        this.status = status;
        this.id = id;
        this.text = text;
        this.type = type;
        this.options = options;
        this.CorrectAnswers = CorrectAnswers;
        this.longAnswer = longAnswer;

    }

    public QuestionDto(String status) {
        this.status = status;
    }

    public QuestionDto(String status, Long id) {
        this.status = status;
        this.id = id;
    }




    public String getStatus() {
            return status;
        }
    public void setStatus(String status) {
        this.status = status;
    }
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getText() { return text; }
        public void setText(String text) { this.text = text; }

        public QuestionType getType() { return type; }
        public void setType(QuestionType type) { this.type = type; }

        public List<String> getOptions() { return options; }
        public void setOptions(List<String> options) { this.options = options; }

        public String getCorrectAnswers() { return CorrectAnswers; }
        public void setCorrectAnswers(String correctAnswers) { this.CorrectAnswers = CorrectAnswers; }

        public String getLongAnswerKey() { return longAnswer; }
        public void setLongAnswerKey(String longAnswerKey) { this.longAnswer = longAnswer; }
        public Long getQuizId() { return quizId; }
        public void setQuizId(Long quizId) { this.quizId = quizId; }
    }


