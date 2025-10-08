package com.prasant.questionService.dao;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.prasant.questionService.model.Question;

import java.util.List;



@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer> {
Page<Question> findByCategory(String category,Pageable pageable);
// List<Question> findAllExceptRightAnswer();
void removeById(int id);

@Query(value = "SELECT q.id fROM question q where q.category = :category ORDER BY RANDOM() LIMIT :numQ", nativeQuery = true)
List<Integer> findRandomQuestionByCategory(String category, int numQ);
}
