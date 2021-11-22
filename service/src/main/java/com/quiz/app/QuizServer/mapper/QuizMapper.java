package com.quiz.app.QuizServer.mapper;

import com.quiz.app.QuizServer.domain.Question;
import com.quiz.app.model.Quiz;
import java.util.ArrayList;
import java.util.List;

public final class QuizMapper {
    private QuizMapper(){

    }

    public static Quiz mapQuiz(String gameId, List<Question> domainQuestions){
        Quiz quiz = new Quiz();
        quiz.setGameId(gameId);
        quiz.setQuestions(mapQuestions(domainQuestions));
        return quiz;
    }

    private static List<com.quiz.app.model.Question> mapQuestions(List<Question> domainQuestions) {
        List<com.quiz.app.model.Question> questions = new ArrayList<>();

        for(Question domainQuestion : domainQuestions){
            questions.add(mapQuestion(domainQuestion));
        }
        return questions;
    }

    private static com.quiz.app.model.Question mapQuestion(Question domainQuestion) {
        com.quiz.app.model.Question question = new com.quiz.app.model.Question();
        question.setQuestion(domainQuestion.getQuestion());
        question.setAnswer(domainQuestion.getAnswer());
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
}
