package com.prasant.quizApp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.prasant.quizApp.dao.QuestionRepo;
import com.prasant.quizApp.model.Question;


@Service
public class QuestionService {
	
	@Autowired
	private QuestionRepo repo;

	public ResponseEntity<List<Question>> getAllQuestion() {
		try {
			return new ResponseEntity<>(repo.findAll(), HttpStatus.OK);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
	}

	public ResponseEntity<Page<Question>> getAllQuestionByCategory(String category,Pageable pageable) {
		
		try {
		return new ResponseEntity<>(repo.findByCategory(category, pageable), HttpStatus.OK);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return new ResponseEntity<>(Page.empty(), HttpStatus.BAD_REQUEST);
		}

	public ResponseEntity<String> addOrUpdateQuestion(Question question) {
		repo.save(question);
		try {
			return new ResponseEntity<>("added successfully", HttpStatus.CREATED);
			}
			catch (Exception e) {
				e.printStackTrace();
			}
			return new ResponseEntity<>("Something went wrong", HttpStatus.BAD_REQUEST);
			}

	public ResponseEntity<String> deleteQuestionById(int id) {
		repo.removeById(id);
		try {
			return new ResponseEntity<>("deleted successfully", HttpStatus.ACCEPTED);
			}
			catch (Exception e) {
				e.printStackTrace();
			}
			return new ResponseEntity<>("Can't Delete", HttpStatus.BAD_REQUEST);
	}

}
