package com.eddie.quiz_service.service;

import com.eddie.quiz_service.feign.QuizInterface;
import com.eddie.quiz_service.model.QuestionWrapper;
import com.eddie.quiz_service.model.Quiz;
import com.eddie.quiz_service.model.Response;
import com.eddie.quiz_service.repository.QuizRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {

    private final QuizInterface quizInterface;
    private final QuizRepository quizRepo;

    public QuizService(QuizInterface quizInterface, QuizRepository quizRepo) {
        this.quizInterface = quizInterface;
        this.quizRepo = quizRepo;
    }

    public ResponseEntity<String> createQuiz(String category,
                                             int noOfQ,
                                             String title) {

        // call the generate endpoint from question-service
        // using RestTemplate - GET http://localhost:8080/question/generate
        List<Integer> questionIds = quizInterface.getQuestionsForQuiz(category, noOfQ).getBody();

        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questionIds);

        quizRepo.save(quiz);

        return new ResponseEntity<>("Success", HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(int quizId) {
        Optional<Quiz> quiz = quizRepo.findById(quizId);
        List<Integer> questionIdsFromDb = quiz.get().getQuestionIds();
        List<QuestionWrapper> questions = quizInterface.getQuestionsByIdsForQuiz(questionIdsFromDb).getBody();

        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateScore(int id, List<Response> responses) {
        ResponseEntity<Integer> right = quizInterface.getScore(responses);

        return right;
    }
}
