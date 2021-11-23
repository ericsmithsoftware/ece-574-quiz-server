package com.quiz.app.QuizServer.mapper;

import com.quiz.app.QuizServer.cache.TopPlayers;
import com.quiz.app.QuizServer.cache.UserScores;
import com.quiz.app.QuizServer.domain.Question;
import com.quiz.app.model.Leaderboard;
import com.quiz.app.model.Position;
import com.quiz.app.model.Quiz;
import com.quiz.app.model.TopicList;

import java.util.*;
import java.util.stream.Collectors;

public final class ClientTypeMapper {
    private ClientTypeMapper(){

    }

    public static Quiz mapQuiz(String quizId, Map<String, Question> domainQuestionMap){
        Quiz quiz = new Quiz();
        quiz.setQuizId(quizId);
        quiz.setQuestions(mapQuestions(domainQuestionMap));
        return quiz;
    }

    private static List<com.quiz.app.model.Question> mapQuestions(Map<String, Question> domainQuestionMap) {
        return  domainQuestionMap.values().stream().map(ClientTypeMapper::mapQuestion).collect(Collectors.toList());
    }

    private static com.quiz.app.model.Question mapQuestion(Question domainQuestion) {
        com.quiz.app.model.Question question = new com.quiz.app.model.Question();
        question.setQuestion(domainQuestion.getQuestion());
        question.setChoices(mapChoices(domainQuestion));
        return question;
    }

    private static List<String> mapChoices(Question domainQuestion) {
        List<String> choices = new ArrayList<>();
        choices.add(domainQuestion.getChoice1());
        choices.add(domainQuestion.getChoice2());
        choices.add(domainQuestion.getChoice3());
        choices.add(domainQuestion.getChoice4());
        return choices;
    }

    public static TopicList mapTopics(List<String> topicNames){
        TopicList topicList = new TopicList();
        if(!topicNames.isEmpty()){
            topicList.setTopics(topicNames);
        }
        return topicList;
    }

    public static Leaderboard mapLeaderBoard(TopPlayers topPlayers) {
        Leaderboard leaderboard = new Leaderboard();

        List<UserScores> userScoresList = topPlayers.getUserScores();
        Collections.sort(userScoresList);
        Collections.reverse(userScoresList);

        for(int i = 0; i < userScoresList.size(); i++){
            if(i >= 3){
                break;
            }
            String username = userScoresList.get(i).getUsername();
            leaderboard.add(createPosition(1+i, username));
        }
       return leaderboard;
    }

    public static Position createPosition(int place, String value){
        Position position = new Position();
        position.setPlace(place);
        position.setName(value);
        return position;
    }

}
