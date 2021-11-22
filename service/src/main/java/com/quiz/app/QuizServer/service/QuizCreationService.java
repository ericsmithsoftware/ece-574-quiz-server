package com.quiz.app.QuizServer.service;

import com.quiz.app.QuizServer.cache.QuizContext;
import com.quiz.app.QuizServer.domain.Question;
import com.quiz.app.QuizServer.mapper.QuizMapper;
import com.quiz.app.QuizServer.repository.GameContextRepository;
import com.quiz.app.QuizServer.repository.QuestionRepository;
import com.quiz.app.model.Quiz;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class QuizCreationService {

    private static final int ID_LENGTH = 6;

    private final QuestionRepository questionRepository;
    private final GameContextRepository gameContextRepository;

    @Autowired
    public QuizCreationService(QuestionRepository questionRepository, GameContextRepository gameContextRepository){
        this.questionRepository = questionRepository;
        this.gameContextRepository = gameContextRepository;
    }

    public Quiz createNewQuiz(int numQuestions, String topic) {
        List<Question> questions = questionRepository.findByTopicIgnoreCase(topic);
        List<Question> quizQuestions = getNumQuestionsFromList(numQuestions, questions);

        String quizId = generateGameId();

        QuizContext quizContext = new QuizContext()
                .setId(quizId)
                .setQuestionsList(quizQuestions);

        gameContextRepository.save(quizContext);

        return QuizMapper.mapQuiz(quizId, quizQuestions);
    }

    private List<Question> getNumQuestionsFromList(int numQuestions, List<Question> questions) {
        Collections.shuffle(questions);
        return questions.subList(0, numQuestions);
    }

    private String generateGameId() {
        return RandomStringUtils.randomAlphabetic(ID_LENGTH);
    }
}
