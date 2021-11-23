package com.quiz.app.QuizServer.validation;

import com.quiz.app.QuizServer.exception.BadRequestException;
import com.quiz.app.QuizServer.exception.NotFoundException;
import com.quiz.app.model.Submissions;

public final class RequestValidator {

    private RequestValidator(){

    }

    public static void validateCreateQuiz(Integer numQuestions, String topic){
        validateNumQuestions(numQuestions);
        validateTopic(topic);
    }

    private static void validateTopic(String topic) {
        if(null == topic || topic.isEmpty()){
            throw new BadRequestException("Topic validation failed. A topic must be provided");
        }
    }

    private static void validateNumQuestions(Integer numQuestions){
        if(null == numQuestions){
            throw new BadRequestException("NumQuestions cannot be null");
        }
        if(numQuestions < 5){
            throw new BadRequestException("NumQuestions must greater than 5");
        }
        if(numQuestions > 20){
            throw new BadRequestException("NumQuestions must less than 20");
        }
    }

    public static void validateGradeQuiz(String quizId, Submissions submissions) {
        validateQuizId(quizId);
        if(null == submissions || null == submissions.getSubmissions() || submissions.getSubmissions().isEmpty()) {
            throw new NotFoundException("Quiz not found");
        }
    }

    public static void validateQuizId(String quizId) {
        if(null == quizId){
            throw new NotFoundException("QuizId cannot be null");
        }
    }
}
