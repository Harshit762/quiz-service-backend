package com.quizserver.Dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class QuizDto {
    private String message;
    private Long id;
    private String title;

    public QuizDto() {}


    public QuizDto(String message) {
        this.message = message;
    }


    public QuizDto(String message, Long id, String title) {
        this.message = message;
        this.id = id;
        this.title = title;
    }

    public QuizDto(String message, Long id) {
        this.message = message;
        this.id = id;
    }


    public String getMessage() { return message; }
   public void setMessage(String message) { this.message = message; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}



