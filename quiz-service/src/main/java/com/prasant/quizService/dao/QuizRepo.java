package com.prasant.quizService.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prasant.quizService.model.Quiz;

@Repository
public interface QuizRepo extends JpaRepository<Quiz, Integer>{

	void findAllById(int id);

}
