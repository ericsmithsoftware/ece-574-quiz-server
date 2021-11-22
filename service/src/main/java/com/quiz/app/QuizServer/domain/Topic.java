package com.quiz.app.QuizServer.domain;

import javax.persistence.*;

@Entity
@Table(name = "TOPIC")
public class Topic {

    public Topic(){

    }

    @Id
    @GeneratedValue
    @Column(name="ID")
    private Integer id;

    @Column(name="NAME")
    private String name;

    public Integer getId() {
        return id;
    }

    public Topic setId(int id) {
       this.id = id;
       return this;
    }

    public String getName() {
        return name;
    }

    public Topic setName(String name) {
        this.name = name;
        return this;
    }

}
