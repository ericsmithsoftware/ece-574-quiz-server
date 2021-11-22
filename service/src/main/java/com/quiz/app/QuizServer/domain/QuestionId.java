package com.quiz.app.QuizServer.domain;

import java.io.Serializable;
import java.util.Objects;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        QuestionId that = (QuestionId) o;
        return Objects.equals(question, that.question) && topic.equals(that.topic);
    }

    @Override
    public int hashCode() {
        return Objects.hash(question, topic);
    }
}
