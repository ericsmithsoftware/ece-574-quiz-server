package com.quiz.app.QuizServer.cache;

public class UserScores implements Comparable<UserScores> {
    private String username;
    private Integer score;

    public UserScores(){

    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    @Override
    public int compareTo(UserScores o) {
        return getScore().compareTo(o.getScore());
    }
}
