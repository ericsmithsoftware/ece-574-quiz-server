package com.quiz.app.QuizServer.service;

import com.quiz.app.QuizServer.cache.QuizContext;
import com.quiz.app.QuizServer.domain.Question;
import com.quiz.app.QuizServer.exception.NotFoundException;
import com.quiz.app.QuizServer.mapper.ClientTypeMapper;
import com.quiz.app.QuizServer.repository.QuizContextRepository;
import com.quiz.app.QuizServer.repository.QuestionRepository;
import com.quiz.app.model.Quiz;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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
        Map<String, Question> quizQuestionsMap = getRandomNumQuestionsAsMap(numQuestions, questions);

        String quizId = generateQuizId();

        QuizContext quizContext = new QuizContext()
            .setId(quizId).setQuestionsMap(quizQuestionsMap);

        quizContextRepository.save(quizContext);

        return ClientTypeMapper.mapQuiz(quizId, quizQuestionsMap);
    }

    public Quiz takeExistingQuiz(String quizId){
        Optional<QuizContext> optionalQuizContext = quizContextRepository.findById(quizId);
        if(!optionalQuizContext.isPresent() || null == optionalQuizContext.get().getQuestionsMap()){
            throw new NotFoundException("Unable to find " + quizId +" in cache");
        }
        return ClientTypeMapper.mapQuiz(quizId, optionalQuizContext.get().getQuestionsMap());
    }

    private Map<String, Question> getRandomNumQuestionsAsMap(int numQuestions, List<Question> questions) {
        Collections.shuffle(questions);
        List<Question> randomQuestionsList = questions.subList(0, numQuestions);

        Map<String, Question> questionMap = new HashMap<>();
        for(Question question : randomQuestionsList) {
            questionMap.put(question.getQuestion(), question);
        }
        return questionMap;
    }

    private String generateQuizId() {
        return RandomStringUtils.randomAlphabetic(ID_LENGTH);
    }
}
