package com.quiz.app.QuizServer.service;

import com.quiz.app.QuizServer.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MetadataService {

    public MetadataService(){

    }

    public List<String> getTopics() {
        List<String> topics = new ArrayList<>();

        if(topics.isEmpty()){
            throw new NotFoundException("No Topics were found");
        }

        return topics;
    }
}
