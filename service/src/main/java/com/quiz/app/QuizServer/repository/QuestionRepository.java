package com.quiz.app.QuizServer.repository;

import com.quiz.app.QuizServer.domain.Question;
import org.springframework.data.repository.CrudRepository;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends CrudRepository<Question, Integer> {

    List<Question> findByTopicIgnoreCase(@NonNull String topic);
}
