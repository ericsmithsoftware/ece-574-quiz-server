package com.quiz.app.QuizServer.domain;

import java.io.Serializable;

public class QuestionId implements Serializable {

    public QuestionId(){

    }

    private String question;

    private String topic;

    // default constructor

    public QuestionId(String question, String topic) {
        this.question = question;
        this.topic = topic;
    }
}
