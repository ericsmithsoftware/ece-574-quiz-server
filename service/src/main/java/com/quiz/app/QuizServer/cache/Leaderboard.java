package com.quiz.app.QuizServer.cache;

import org.springframework.data.redis.core.RedisHash;

import java.util.LinkedHashMap;

@RedisHash
public class Leaderboard {
    private String quizId;
    private Place[] placings;
    private LinkedHashMap<Integer, Place> places;

    public Leaderboard(String quizId){
        placings = new Place[5];
        this.quizId = quizId;
    }


}
