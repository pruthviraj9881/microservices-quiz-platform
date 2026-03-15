package com.example.Question.repo;

import com.example.Question.model.Question;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer> {

    List<Question> findByCategoryIgnoreCase(String category);


    @Query(value = "SELECT q.id FROM question q WHERE q.category = :category ORDER BY RANDOM() LIMIT :quizNums", nativeQuery = true)
    List<Integer> findAllByCategoryAndNumber(String category, int quizNums);

}