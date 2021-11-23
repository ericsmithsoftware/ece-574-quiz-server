package com.quiz.app.QuizServer.repository;

import com.quiz.app.QuizServer.cache.TopPlayers;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TopPlayersRepository extends CrudRepository<TopPlayers, String> {

}
