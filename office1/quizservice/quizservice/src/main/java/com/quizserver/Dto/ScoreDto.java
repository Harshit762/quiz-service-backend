package com.quizserver.Dto;

public class ScoreDto {

    private Long submissionId;
    private Long quizId;
    private Long userId;
    private int totalScore;

    public ScoreDto(Long submissionId, Long quizId, Long userId, int totalScore) {
        this.submissionId = submissionId;
        this.quizId = quizId;
        this.userId = userId;
        this.totalScore = totalScore;
    }

    // Getters
    public Long getSubmissionId() {
        return submissionId;
    }

    public Long getQuizId() {
        return quizId;
    }

    public Long getUserId() {
        return userId;
    }

    public int getTotalScore() {
        return totalScore;
    }

    // Setters
    public void setSubmissionId(Long submissionId) {
        this.submissionId = submissionId;
    }

    public void setQuizId(Long quizId) {
        this.quizId = quizId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setTotalScore(int totalScore) {
        this.totalScore = totalScore;
    }
}



