package com.quiz.app.QuizServer.service;

import com.quiz.app.QuizServer.domain.Topic;
import com.quiz.app.QuizServer.exception.NotFoundException;
import com.quiz.app.QuizServer.repository.TopicRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MetadataService {

    private static final Logger LOGGER = LoggerFactory.getLogger(MetadataService.class);

    private final TopicRepository topicRepository;

    @Autowired
    public MetadataService(TopicRepository topicRepository){
        this.topicRepository = topicRepository;
    }

    public List<String> getTopics() {
        List<String> topics = new ArrayList<>();
        try{
            Optional<List<Topic>> optTopicList = Optional.of(topicRepository.findAll());

            optTopicList.ifPresent(topicList ->
                    topicList.forEach(topic -> topics.add(topic.getName())));

            if(topics.isEmpty()){
                LOGGER.warn("No topics were found");
                throw new NotFoundException("Topics empty");
            }
        } catch (Exception e){
            LOGGER.error(e.getMessage());
            throw new NotFoundException("Unable to find topics");
        }

        return topics;
    }
}
