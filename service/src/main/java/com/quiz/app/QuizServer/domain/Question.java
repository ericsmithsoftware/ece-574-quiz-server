package com.quiz.app.QuizServer.domain;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "QUESTION")
@IdClass(QuestionId.class)
public class Question implements Serializable {

    public Question(){

    }

    @Id
    @Column(name="QUESTION")
    private String question;

    @Id
    @Column(name="TOPIC")
    private String topic;

    @Column(name="CHOICE_ONE")
    private String choice1;

    @Column(name="CHOICE_TWO")
    private String choice2;

    @Column(name="CHOICE_THREE")
    private String choice3;

    @Column(name="CHOICE_FOUR")
    private String choice4;

    @Column(name="ANSWER")
    private String answer;

    public String getQuestion() {
        return question;
    }

    public Question setQuestion(String question) {
        this.question = question;
        return this;
    }

    public String getTopic() {
        return topic;
    }

    public Question setTopic(String topic) {
        this.topic = topic;
        return this;
    }

    public String getChoice1() {
        return choice1;
    }

    public Question setChoice1(String choice1) {
        this.choice1 = choice1;
        return this;
    }

    public String getChoice2() {
        return choice2;
    }

    public Question setChoice2(String choice2) {
        this.choice2 = choice2;
        return this;
    }

    public String getChoice3() {
        return choice3;
    }

    public Question setChoice3(String choice3) {
        this.choice3 = choice3;
        return this;
    }

    public String getChoice4() {
        return choice4;
    }

    public Question setChoice4(String choice4) {
        this.choice4 = choice4;
        return this;
    }

    public String getAnswer() {
        return answer;
    }

    public Question setAnswer(String answer) {
        this.answer = answer;
        return this;
    }
}
