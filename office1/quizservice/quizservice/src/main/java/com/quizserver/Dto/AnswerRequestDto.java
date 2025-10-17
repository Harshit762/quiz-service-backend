package com.quizserver.Dto;

public class AnswerRequestDto {
    private String providedAnswer;
    private String longAnswer;
    private Long questionId;
    private Long submissionId;

    public String getProvidedAnswer() { return providedAnswer; }
    public void setProvidedAnswer(String providedAnswer) { this.providedAnswer = providedAnswer; }

    public String getLongAnswer() { return longAnswer; }
    public void setLongAnswer(String longAnswer) { this.longAnswer = longAnswer; }

    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }

    public Long getSubmissionId() { return submissionId; }
    public void setSubmissionId(Long submissionId) { this.submissionId = submissionId; }
}

