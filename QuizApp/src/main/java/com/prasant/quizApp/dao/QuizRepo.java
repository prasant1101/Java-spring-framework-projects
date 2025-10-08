package com.prasant.quizApp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prasant.quizApp.model.Quiz;

@Repository
public interface QuizRepo extends JpaRepository<Quiz, Integer>{

	void findAllById(int id);

}
