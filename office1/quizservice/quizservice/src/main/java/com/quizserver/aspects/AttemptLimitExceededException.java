package com.quizserver.aspects;

public class AttemptLimitExceededException extends RuntimeException {
    public AttemptLimitExceededException(String message) {
        super(message);
    }
}

