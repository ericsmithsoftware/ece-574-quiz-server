package com.quiz.app.QuizServer.repository;

import com.quiz.app.QuizServer.cache.GameContext;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameContextRepository extends CrudRepository<GameContext, String> {

}
