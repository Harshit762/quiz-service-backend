package com.quizserver.Dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.quizserver.entities.Answer;
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AnswerDto {
    private String message;
    private Long id;
    private Long submissionId;
    private Long questionId;
    private String providedAnswer;
    private String longAnswer;

    public AnswerDto() {}

    // For status messages only
    public AnswerDto(String message) {
        this.message = message;
    }

    // Constructor mapping from entity
//    public AnswerDto(Answer answer) {
//        this.message = "Answer Found";
//        this.id = answer.getId();
//        this.submissionId = answer.getSubmission() != null ? answer.getSubmission().getId() : null;
//        this.questionId = answer.getQuestion() != null ? answer.getQuestion().getId() : null;
//        this.providedAnswer = answer.getProvidedAnswer();
//        this.longAnswer = answer.getLongAnswer();
//    }

    public AnswerDto(String message, Long id, Long submissionId, Long questionId, String providedAnswer, String longAnswer) {
        this.message = message;
        this.id = id;
        this.submissionId = submissionId;
        this.questionId = questionId;
        this.providedAnswer = providedAnswer;
        this.longAnswer = longAnswer;
    }
    public AnswerDto(String message,Long id){
        this.message=message;
        this.id=id;
    }

    // Getters and Setters
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getSubmissionId() { return submissionId; }
    public void setSubmissionId(Long submissionId) { this.submissionId = submissionId; }

    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }

    public String getProvidedAnswer() { return providedAnswer; }
    public void setProvidedAnswer(String providedAnswer) { this.providedAnswer = providedAnswer; }

    public String getLongAnswer() { return longAnswer; }
    public void setLongAnswer(String longAnswer) { this.longAnswer = longAnswer; }
}
