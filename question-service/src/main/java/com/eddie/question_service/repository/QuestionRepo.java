package com.eddie.question_service.repository;

import com.eddie.question_service.model.Question;
import com.eddie.question_service.model.QuestionWrapper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer> {

    List<Question> findByCategoryIgnoreCase (String category);

    @Query(value = "SELECT * FROM question q WHERE q.category = :category ORDER BY RANDOM() LIMIT 5", nativeQuery = true)
    List<Question> findRandomQuestionsByCategory(String category, int noOfQ);

    @Query(value = "select q.id, q.question_title, q.option1, q.option2, q.option3, q.option4 from question q inner join quiz_questions qq on q.id = qq.questions_id WHERE qq.quiz_id = :quizId", nativeQuery = true)
    List<QuestionWrapper> findQuizQuestionsByQuizId(@Param("quizId") int quizId);

    @Query(value = "select q from Question q WHERE q.id IN (:quizIds)")
    List<Question> findQuestionsByIds(@Param("quizIds") List<Integer> quizId);
}
