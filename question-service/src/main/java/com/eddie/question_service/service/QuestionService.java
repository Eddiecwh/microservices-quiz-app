package com.eddie.question_service.service;


import com.eddie.question_service.model.Question;
import com.eddie.question_service.model.QuestionWrapper;
import com.eddie.question_service.model.Response;
import com.eddie.question_service.repository.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionRepo questionRepo;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionRepo.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        } return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try {
            return new ResponseEntity<>(questionRepo.findByCategoryIgnoreCase(category), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<String> addQuestion(Question question) {
        try {
            questionRepo.save(question);
            return new ResponseEntity<>("Success", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(new String("Bad Request"), HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, int numQuestions) {
        List<Integer> result = new ArrayList<>();

        List<Question> questions = questionRepo.findRandomQuestionsByCategory(category, numQuestions);

        System.out.println("questions: " + questions.toString());

        try {
            for (Question question : questions) {
                result.add(question.getId());
            }

            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
        }
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsByIdsForQuiz(List<Integer> questionIds) {
        List<Question> result = questionRepo.findQuestionsByIds(questionIds);
        List<QuestionWrapper> resultWrapper = new ArrayList<>();

        for (Question question : result) {
            QuestionWrapper wrapper = new QuestionWrapper();

            wrapper.setId(question.getId());
            wrapper.setQuestionTitle(question.getQuestionTitle());
            wrapper.setOption1(question.getOption1());
            wrapper.setOption2(question.getOption2());
            wrapper.setOption3(question.getOption3());
            wrapper.setOption4(question.getOption4());

            resultWrapper.add(wrapper);
        }

        return new ResponseEntity<>(resultWrapper, HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {
        int right = 0;

        for (Response resp : responses) {
            Question question = questionRepo.findById(resp.getId()).get();
            if (resp.getResponse().equals(question.getRight_answer())) {
                right++;
            }
        }

        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}
