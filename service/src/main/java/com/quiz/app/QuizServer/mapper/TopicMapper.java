package com.quiz.app.QuizServer.mapper;

import com.quiz.app.model.TopicList;
import java.util.List;

public final class TopicMapper {

    private TopicMapper(){

    }

    public static TopicList mapTopics(List<String> topicNames){
        TopicList topicList = new TopicList();
        if(!topicNames.isEmpty()){
            topicList.setTopics(topicNames);
        }
        return topicList;
    }
}
