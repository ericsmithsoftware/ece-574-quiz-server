package com.quiz.app.QuizServer.service;

import com.quiz.app.QuizServer.mapper.TopicMapper;
import com.quiz.app.model.Quiz;
import com.quiz.app.model.TopicList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class ServiceFacade {

    private QuizService quizService;
    private MetadataService metadataService;
    private QuizCreationService quizCreationService;

    @Autowired
    public ServiceFacade(QuizService quizService, MetadataService metadataService, QuizCreationService quizCreationService){
        this.quizService = quizService;
        this.metadataService = metadataService;
        this.quizCreationService = quizCreationService;
    }

    public Quiz createGame(int numQuestions, String topic){
        return quizCreationService.createNewQuiz(numQuestions, topic);
    }

    public TopicList getTopics() {
        List<String> topicsNames = metadataService.getTopics();
        return TopicMapper.mapTopics(topicsNames);
    }
}
