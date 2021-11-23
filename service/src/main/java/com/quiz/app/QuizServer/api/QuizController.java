package com.quiz.app.QuizServer.api;

import com.quiz.app.QuizServer.exception.BadRequestException;
import com.quiz.app.QuizServer.service.ServiceFacade;
import com.quiz.app.api.QuizApi;
import com.quiz.app.model.Leaderboard;
import com.quiz.app.model.Questions;
import com.quiz.app.model.Quiz;
import com.quiz.app.model.Submissions;
import com.quiz.app.model.TopicList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/")
public class QuizController implements QuizApi {

    private static final Logger LOGGER = LoggerFactory.getLogger(QuizController.class);
    private final ServiceFacade serviceFacade;

    @Autowired
    public QuizController(ServiceFacade serviceFacade){
        this.serviceFacade = serviceFacade;
    }

    @Override
    public ResponseEntity<TopicList> getTopics() {
        try {
            TopicList topicList = serviceFacade.getTopics();
            return new ResponseEntity<>(topicList, HttpStatus.OK);
        }
        catch(Exception e) {
            LOGGER.info("End getTopics - INTERNAL_ERROR: {}", e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<Quiz> createQuiz(Integer numQuestions, String topic) {
        try {
            Quiz quiz = serviceFacade.createQuiz(numQuestions, topic);
            return new ResponseEntity<>(quiz, HttpStatus.OK);
        } catch(BadRequestException e) {
            LOGGER.info("End createQuiz - BAD_REQUEST");
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        catch(Exception e) {
            e.printStackTrace();
            LOGGER.info("End createQuiz - INTERNAL_ERROR");
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<Leaderboard> gradeQuiz(String quizId, Submissions submissions) {
        try {
            Leaderboard leaderboard = serviceFacade.gradeQuiz(quizId, submissions);
            return new ResponseEntity<>(leaderboard, HttpStatus.OK);
        } catch(BadRequestException e) {
            LOGGER.info("End gradeQuiz - BAD_REQUEST");
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        } catch(Exception e) {
            e.printStackTrace();
            LOGGER.info("End gradeQuiz - INTERNAL_ERROR");
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<Quiz> takeQuiz(String quizId) {
        try {
            Quiz quiz = serviceFacade.takeQuiz(quizId);
            return new ResponseEntity<>(quiz, HttpStatus.OK);
        } catch(BadRequestException e) {
            LOGGER.info("End takeQuiz - BAD_REQUEST");
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        catch(Exception e) {
            e.printStackTrace();
            LOGGER.info("End takeQuiz - INTERNAL_ERROR");
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public ResponseEntity<Void> addQuestions(String topic, Questions questions) {
        LOGGER.info("Begin addQuestions - topic: {}, questions: {}", topic, questions.toString());
        //add validation to ensure that question statement has a ? at the end
        // add validation that the answer .equals one of the questions
        LOGGER.info("End addQuestions");
        return null;
    }
}