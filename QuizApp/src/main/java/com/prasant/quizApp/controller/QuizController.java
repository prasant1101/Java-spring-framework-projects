package com.prasant.quizApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.prasant.quizApp.model.QuestionWrapper;
import com.prasant.quizApp.model.Response;
import com.prasant.quizApp.service.QuizService;



@RestController
@RequestMapping("quiz")
public class QuizController {
	
	@Autowired
	QuizService service;
	
	@PostMapping("create")
	public ResponseEntity<String> createQuizByCategory(@RequestParam String category, @RequestParam int numQ, @RequestParam String qTitle){
		
		return service.createQuizByCategory(category, numQ, qTitle);
	}
	
	@GetMapping("get/{id}")
	public ResponseEntity<List<QuestionWrapper>> getQuizById(@PathVariable int id){
		return service.getQuizById(id);
	}
	
	@PostMapping("submit/{id}")
	public ResponseEntity<Integer> calculateScore(@PathVariable int id, @RequestBody List<Response> response){
		return service.calculateScore(id, response);
	}
	

}
