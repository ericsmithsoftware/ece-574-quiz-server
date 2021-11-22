package com.quiz.app.QuizServer.repository;

import com.quiz.app.QuizServer.cache.QuizContext;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameContextRepository extends CrudRepository<QuizContext, String> {

}
