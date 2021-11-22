package com.quiz.app.QuizServer.cache;

import com.quiz.app.QuizServer.domain.Question;
import org.springframework.data.redis.core.RedisHash;
import java.util.List;

@RedisHash
public class GameContext {

    private String id;
    private List<Question> questionsList;

    public GameContext() {

    }

    public String getId() {
        return id;
    }

    public GameContext setId(String id) {
        this.id = id;
        return this;
    }

    public List<Question> getQuestionsList() {
        return questionsList;
    }

    public GameContext setQuestionsList(List<Question> questionsList) {
        this.questionsList = questionsList;
        return this;
    }
}
