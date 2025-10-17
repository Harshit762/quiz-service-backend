package com.quizserver.Dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.quizserver.entities.Submission;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SubmissionDto {
    private String status;
    private Long id;
    private Long quizId;
    private Long userId;
    private LocalDateTime submittedAt;
    private List<AnswerDto> answers;

    public SubmissionDto() {}

    // For status messages only
    public SubmissionDto(String message) {

        this.status = message;
    }


//    public SubmissionDto(String status, Submission submission) {
//        this.status = status;
//        this.id = submission.getId();
//        this.quizId = submission.getQuiz() != null ? submission.getQuiz().getId() : null;
//        this.userId = submission.getUserId();
//        this.submittedAt = submission.getSubmittedAt();
//
//
//        if (submission.getAnswers() != null) {
//            this.answers = submission.getAnswers()
//                    .stream()
//                    .map(AnswerDto::new)
//                    .collect(Collectors.toList());
//        }
//    }

    public SubmissionDto(String status, Long id, Long quizId, Long userId, LocalDateTime submittedAt) {
        this.status = status;
        this.id = id;
        this.quizId = quizId;
        this.userId = userId;
        this.submittedAt = submittedAt;
    }
    public SubmissionDto(String message,Long id){
        this.status=message;
        this.id=id;
    }


    // Getters and Setters
    public String getStatus() { return status; }
    public void setStatus(String Status) { this.status = status; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getQuizId() { return quizId; }
    public void setQuizId(Long quizId) { this.quizId = quizId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public LocalDateTime getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }

    public List<AnswerDto> getAnswers() { return answers; }
    public void setAnswers(List<AnswerDto> answers) { this.answers = answers; }
}
