package com.quiz.app.QuizServer.service;

import com.quiz.app.QuizServer.mapper.GameMapper;
import com.quiz.app.model.Game;
import org.springframework.stereotype.Service;

@Service
public class GameService {

    public GameService(){

    }

    public Game createGame(int numQuestions, String topic) {

        //potential design rework here so that we don't need to cache the topic/questions?
        //or need to save the above
        //generate gameId
        String gameId = generateGameId();

        return GameMapper.mapGame("");
    }

    private String generateGameId() {
        return "1234ASDF";
    }


}
