package com.quiz.app.QuizServer.repository;

import com.quiz.app.QuizServer.domain.Topic;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TopicRepository extends CrudRepository<Topic, Integer> {
    List<Topic> findAll();
}
