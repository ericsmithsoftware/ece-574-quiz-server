package com.quiz.app.QuizServer.service;

import com.quiz.app.QuizServer.mapper.ClientTypeMapper;
import com.quiz.app.QuizServer.validation.RequestValidator;
import com.quiz.app.model.Leaderboard;
import com.quiz.app.model.Quiz;
import com.quiz.app.model.Submissions;
import com.quiz.app.model.TopicList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class ServiceFacade {

    private static final Logger LOGGER = LoggerFactory.getLogger(ServiceFacade.class);

    private QuizGraderService quizGraderService;
    private TopicService topicService;
    private QuizCreationService quizCreationService;

    @Autowired
    public ServiceFacade(QuizGraderService quizGraderService, TopicService topicService, QuizCreationService quizCreationService){
        this.quizGraderService = quizGraderService;
        this.topicService = topicService;
        this.quizCreationService = quizCreationService;
    }

    public Quiz createQuiz(int numQuestions, String topic){
        LOGGER.info("Begin createQuiz - topic: {}. numQuestions: {}", topic, numQuestions);
        RequestValidator.validateCreateQuiz(numQuestions, topic);
        Quiz quiz = quizCreationService.createNewQuiz(numQuestions, topic);
        LOGGER.info("End createQuiz");
        return quiz;
    }

    public Quiz takeQuiz(String quizId) {
        LOGGER.info("Begin takeQuiz");
        RequestValidator.validateQuizId(quizId);
        Quiz quiz = quizCreationService.takeExistingQuiz(quizId);
        LOGGER.info("End takeQuiz");
        return quiz;
    }

    public TopicList getTopics() {
        LOGGER.info("Begin getTopics");
        List<String> topicNames = topicService.getTopics();
        TopicList topicList = ClientTypeMapper.mapTopics(topicNames);
        LOGGER.info("End getTopics");
        return topicList;
    }

    public Leaderboard gradeQuiz(String quizId, Submissions submissions) {
        LOGGER.info("Begin gradeQuiz");
        RequestValidator.validateGradeQuiz(quizId, submissions);
        Leaderboard leaderboard = quizGraderService.gradeQuiz(quizId, submissions);
        LOGGER.info("End gradeQuiz");
        return leaderboard;
    }
}
