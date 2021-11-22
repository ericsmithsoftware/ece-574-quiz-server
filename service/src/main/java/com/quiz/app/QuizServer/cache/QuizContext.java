package com.quiz.app.QuizServer.cache;

import com.quiz.app.QuizServer.domain.Question;
import org.springframework.data.redis.core.RedisHash;
import java.util.List;

@RedisHash
public class QuizContext {

    private String id;
    private List<Question> questionsList;

    public QuizContext() {

    }

    public String getId() {
        return id;
    }

    public QuizContext setId(String id) {
        this.id = id;
        return this;
    }

    public List<Question> getQuestionsList() {
        return questionsList;
    }

    public QuizContext setQuestionsList(List<Question> questionsList) {
        this.questionsList = questionsList;
        return this;
    }
}
