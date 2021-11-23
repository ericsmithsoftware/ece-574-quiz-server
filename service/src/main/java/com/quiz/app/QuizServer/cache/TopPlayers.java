package com.quiz.app.QuizServer.cache;

import org.springframework.data.redis.core.RedisHash;

import java.util.List;

@RedisHash
public class TopPlayers {

    private String id;
    private List<UserScores> userScores;

    public TopPlayers(){
    }

    public List<UserScores> getUserScores() {
        return userScores;
    }

    public void setUserScores(List<UserScores> userScores) {
        this.userScores = userScores;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
