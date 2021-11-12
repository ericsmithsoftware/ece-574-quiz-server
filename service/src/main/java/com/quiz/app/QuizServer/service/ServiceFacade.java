package com.quiz.app.QuizServer.service;

import com.quiz.app.model.Game;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class ServiceFacade {

    private QuizService quizService;
    private MetadataService metadataService;
    private GameService gameService;

    @Autowired
    public ServiceFacade(QuizService quizService, MetadataService metadataService, GameService gameService){
        this.quizService = quizService;
        this.metadataService = metadataService;
        this.gameService = gameService;
    }

    public Game createGame(int numQuestions, String topic){
        return gameService.createGame(numQuestions, topic);
    }

    public List<String> getTopics() {
        return metadataService.getTopics();
    }
}
