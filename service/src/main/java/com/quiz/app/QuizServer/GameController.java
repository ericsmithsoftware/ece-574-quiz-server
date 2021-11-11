package com.quiz.app.QuizServer;

import com.quiz.app.api.GameApi;
import com.quiz.app.model.Game;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/quiz/v1")
public class GameController implements GameApi {

    @Override
    public ResponseEntity<Game> createGame(Integer numQuestions) {
        return null;
    }
}