package com.quiz.app.QuizServer.service;

import com.quiz.app.QuizServer.cache.QuizContext;
import com.quiz.app.QuizServer.cache.TopPlayers;
import com.quiz.app.QuizServer.cache.UserScores;
import com.quiz.app.QuizServer.domain.Question;
import com.quiz.app.QuizServer.exception.NotFoundException;
import com.quiz.app.QuizServer.mapper.ClientTypeMapper;
import com.quiz.app.QuizServer.repository.TopPlayersRepository;
import com.quiz.app.QuizServer.repository.QuizContextRepository;
import com.quiz.app.model.Leaderboard;
import com.quiz.app.model.Submission;
import com.quiz.app.model.Submissions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QuizGraderService {

    private static final Logger LOGGER = LoggerFactory.getLogger(QuizGraderService.class);
    private final QuizContextRepository quizContextRepository;
    private final TopPlayersRepository topPlayersRepository;

    public QuizGraderService(QuizContextRepository quizContextRepository, TopPlayersRepository topPlayersRepository){
        this.quizContextRepository = quizContextRepository;
        this.topPlayersRepository = topPlayersRepository;
    }

    public Leaderboard gradeQuiz(String quizId, Submissions submissions) {
        Map<String, Question> questionAnswerMap = getQuizFromCache(quizId);

        int score = 0;
        for(Submission submission : submissions.getSubmissions()) {
            score += gradeSubmission(questionAnswerMap, submission);
        }
        LOGGER.info("Score: {}", score);

        TopPlayers topPlayers = getTopPlayers(quizId, submissions.getUsername(), score);
        return ClientTypeMapper.mapLeaderBoard(topPlayers);
    }

    private TopPlayers getTopPlayers(String quizId, String username, int score) {
        Optional<TopPlayers> optTopPlayers = topPlayersRepository.findById(quizId);
        if(optTopPlayers.isEmpty()){
            TopPlayers topPlayers = createAndInitScoreboard(quizId, username, score);
            topPlayersRepository.save(topPlayers);
            return topPlayers;
        }
        TopPlayers topPlayers = optTopPlayers.get();
        UserScores userScores = new UserScores();
        userScores.setScore(score);
        userScores.setUsername(username);
        topPlayers.getUserScores().add(userScores);
        topPlayersRepository.save(topPlayers);
        return topPlayers;
    }

    private TopPlayers createAndInitScoreboard(String quizId, String username, int score) {
        TreeMap<Integer, String> scoreMap = new TreeMap<>();
        scoreMap.put(score, username);
        TopPlayers topPlayers = new TopPlayers();
        topPlayers.setId(quizId);
        List<UserScores> userScoresList = new ArrayList<>();
        UserScores userScores = new UserScores();
        userScores.setUsername(username);
        userScores.setScore(score);
        userScoresList.add(userScores);
        topPlayers.setUserScores(userScoresList);
        return topPlayers;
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
