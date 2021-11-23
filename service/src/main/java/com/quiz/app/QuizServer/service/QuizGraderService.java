package com.quiz.app.QuizServer.service;

import com.quiz.app.QuizServer.cache.QuizContext;
import com.quiz.app.QuizServer.domain.Question;
import com.quiz.app.QuizServer.exception.NotFoundException;
import com.quiz.app.QuizServer.repository.QuizContextRepository;
import com.quiz.app.model.Submission;
import com.quiz.app.model.Submissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.Optional;

@Service
public class QuizGraderService {

    private static final Logger LOGGER = LoggerFactory.getLogger(QuizGraderService.class);
    private final QuizContextRepository quizContextRepository;

    public QuizGraderService(QuizContextRepository quizContextRepository){
        this.quizContextRepository = quizContextRepository;
    }

    public int gradeQuiz(String quizId, Submissions submissions) {
        Map<String, Question> questionAnswerMap = getQuizFromCache(quizId);

        int score = 0;
        for(Submission submission : submissions.getSubmissions()) {
            score += gradeSubmission(questionAnswerMap, submission);
        }
        LOGGER.info("Score: {}", score);
        return score;
    }

    private int gradeSubmission(Map<String, Question> questionAnswerMap, Submission submission) {
        String questionStr = submission.getQuestion();
        Question question = questionAnswerMap.get(questionStr);
        if(null == question){
            throw new NotFoundException("Question not part of this quiz");
        }
        if(question.getAnswer().equalsIgnoreCase(submission.getAnswer())){
            LOGGER.info("{} - submission correct", submission.getQuestion());
            return 1;
        }

        LOGGER.info("{} - submission incorrect", submission.getQuestion());
        return 0;
    }

    private Map<String, Question> getQuizFromCache(String quizId) {
        Optional<QuizContext> optQuizContext = quizContextRepository.findById(quizId);
        if(optQuizContext.isPresent()){
            return optQuizContext.get().getQuestionsMap();
        } else {
            throw new NotFoundException("QuizId not found in cache");
        }
    }
}
