package com.quiz.app.QuizServer.api;

import com.quiz.app.QuizServer.exception.BadRequestException;
import com.quiz.app.QuizServer.service.ServiceFacade;
import com.quiz.app.QuizServer.validation.RequestValidator;
import com.quiz.app.api.GameApi;
import com.quiz.app.model.Questions;
import com.quiz.app.model.Quiz;
import com.quiz.app.model.TopicList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/quiz/v1/")
public class GameController implements GameApi {

    private static final Logger LOGGER = LoggerFactory.getLogger(GameController.class);

    private final ServiceFacade serviceFacade;

    @Autowired
    public GameController(ServiceFacade serviceFacade){
        this.serviceFacade = serviceFacade;
    }

    @Override
    public ResponseEntity<Void> addQuestions(String topic, Questions questions) {
        LOGGER.info("Begin addQuestions - topic: {}, questions: {}", topic, questions.toString());
        //add validation to ensure that question statement has a ? at the end
        // add validation that the answer .equals one of the questions

        LOGGER.info("End addQuestions");
        return null;
    }

    @Override
    public ResponseEntity<Quiz> createGame(Integer numQuestions, String topic) {
        LOGGER.info("Begin createGame - topic: {}. numQuestions: {}", topic, numQuestions);
        ResponseEntity<Quiz> response;
        try{
            RequestValidator.validate(numQuestions, topic);
            Quiz quiz = serviceFacade.createGame(numQuestions, topic);
            response = new ResponseEntity<>(quiz, HttpStatus.OK);
        } catch(BadRequestException e){
            LOGGER.info("End addQuestions - BAD_REQUEST");
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        catch(Exception e){
            e.printStackTrace();
            LOGGER.info("End addQuestions - INTERNAL_ERROR");
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

        LOGGER.info("End addQuestions");
        return response;
    }

    @Override
    public ResponseEntity<TopicList> getTopics() {
        LOGGER.info("Begin getTopics");
        TopicList topicList = serviceFacade.getTopics();
        LOGGER.info("End getTopics");
        return new ResponseEntity<>(topicList, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Quiz> joinGame(String gameId) {
        LOGGER.info("Begin joinGame");
        LOGGER.info("End joinGame");
        return null;
    }
}