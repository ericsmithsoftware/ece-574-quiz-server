package com.quiz.app.QuizServer.service;

import com.quiz.app.QuizServer.cache.QuizContext;
import com.quiz.app.QuizServer.domain.Question;
import com.quiz.app.QuizServer.mapper.QuizMapper;
import com.quiz.app.QuizServer.repository.QuizContextRepository;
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
    private final QuizContextRepository quizContextRepository;

    @Autowired
    public QuizCreationService(QuestionRepository questionRepository, QuizContextRepository quizContextRepository){
        this.questionRepository = questionRepository;
        this.quizContextRepository = quizContextRepository;
    }

    public Quiz createNewQuiz(int numQuestions, String topic) {
        List<Question> questions = questionRepository.findByTopicIgnoreCase(topic);
        List<Question> quizQuestions = getNumQuestionsFromList(numQuestions, questions);

        String quizId = generateQuizId();

        QuizContext quizContext = new QuizContext()
                .setId(quizId)
                .setQuestionsList(quizQuestions);

        quizContextRepository.save(quizContext);

        return QuizMapper.mapQuiz(quizId, quizQuestions);
    }

    private List<Question> getNumQuestionsFromList(int numQuestions, List<Question> questions) {
        Collections.shuffle(questions);
        return questions.subList(0, numQuestions);
    }

    private String generateQuizId() {
        return RandomStringUtils.randomAlphabetic(ID_LENGTH);
    }
}
