package com.quiz.app.QuizServer.mapper;

import com.quiz.app.model.Topics;
import java.util.List;

public final class TopicMapper {

    private TopicMapper(){

    }

    public static Topics mapTopics(List<String> topicNames){
        Topics topics = new Topics();
        if(!topicNames.isEmpty()){
            topics.addAll(topicNames);
        }
        return topics;
    }
}
