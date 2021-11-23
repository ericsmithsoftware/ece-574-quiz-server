package com.quiz.app.QuizServer.exception;

public class BadRequestException extends RuntimeException{

    String errorMessage;
    public BadRequestException(){
        errorMessage = "Please re-check the validity of the request and retry";
    }

    public BadRequestException(String errorMessage){
        this.errorMessage = errorMessage;
    }
}
