package com.quiz.app.QuizServer.mapper;

import com.quiz.app.model.Game;

public final class GameMapper {
    private GameMapper(){

    }

    public static Game mapGame(String gameId){
        Game game = new Game();
        game.setId(gameId);
        return game;
    }
}
