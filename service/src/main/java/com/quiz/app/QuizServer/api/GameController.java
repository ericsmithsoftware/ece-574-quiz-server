package com.quiz.app.QuizServer.api;

import com.quiz.app.QuizServer.exception.BadRequestException;
import com.quiz.app.QuizServer.service.ServiceFacade;
import com.quiz.app.QuizServer.validation.RequestValidator;
import com.quiz.app.api.GameApi;
import com.quiz.app.model.Game;
import com.quiz.app.model.Questions;
import com.quiz.app.model.Quiz;
import com.quiz.app.model.TopicList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/quiz/v1/")
public class GameController implements GameApi {

    private final ServiceFacade serviceFacade;

    @Autowired
    public GameController(ServiceFacade serviceFacade){
        this.serviceFacade = serviceFacade;
    }

    @Override
    public ResponseEntity<Void> addQuestions(String topic, Questions questions) {

        //add validation to ensure that question statement has a ? at the end
        // add validation that the answer .equals one of the questions
        return null;
    }

    @Override
    public ResponseEntity<Game> createGame(Integer numQuestions, String topic) {
        ResponseEntity<Game> response;
        try{
            RequestValidator.validate(numQuestions, topic);
            Game game = serviceFacade.createGame(numQuestions, topic);
            response = new ResponseEntity<>(game, HttpStatus.OK);
        } catch(BadRequestException e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        catch(Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

        return response;
    }

    @Override
    public ResponseEntity<TopicList> getTopics() {
        TopicList topicList = serviceFacade.getTopics();
        return new ResponseEntity<>(topicList, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Quiz> joinGame(String gameId) {
        return null;
    }
}