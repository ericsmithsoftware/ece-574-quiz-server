package com.quiz.app.QuizServer.exception;

public class NotFoundException extends RuntimeException {

    String errorMessage;
    public NotFoundException(){
        errorMessage = "Resource Not Found";
    }

    public NotFoundException(String errorMessage){
        this.errorMessage = errorMessage;
    }
}
