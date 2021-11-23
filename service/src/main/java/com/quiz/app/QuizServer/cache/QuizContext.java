package com.quiz.app.QuizServer.cache;

import com.quiz.app.QuizServer.domain.Question;
import org.springframework.data.redis.core.RedisHash;
import java.util.Map;

@RedisHash
public class QuizContext {

    private String id;
    private Map<String, Question> questionsMap;

    public QuizContext() {

    }

    public String getId() {
        return id;
    }

    public QuizContext setId(String id) {
        this.id = id;
        return this;
    }

    public Map<String, Question> getQuestionsMap() {
        return questionsMap;
    }

    public QuizContext setQuestionsMap(Map<String, Question> questionsMap) {
        this.questionsMap = questionsMap;
        return this;
    }
}
