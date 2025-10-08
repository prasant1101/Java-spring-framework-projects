package com.prasant.questionService.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.prasant.questionService.model.Question;
import com.prasant.questionService.model.QuestionWrapper;
import com.prasant.questionService.model.Response;
import com.prasant.questionService.service.QuestionService;

@RestController
@RequestMapping("question")
public class QuestionController {
	
	@Autowired
	private QuestionService service;
	
	@Autowired
	Environment environment;
	
	@GetMapping("allQuestions")
	public ResponseEntity<List<Question>> getAllQuestion(){
		return service.getAllQuestion();
	}
	 
	@GetMapping("/category/{category}")  //http://localhost:8081/question/category/Java?page=1&size=3
	public ResponseEntity<Page<Question>> getAllQuestionByCategory(@PathVariable String category,
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "10") int size) {

	    Pageable pageable = PageRequest.of(page, size);
	    return service.getAllQuestionByCategory(category, pageable);
	}
	
	
	@PostMapping("add")
	public ResponseEntity<String> addQuestion(@RequestBody Question question) {
		return service.addOrUpdateQuestion(question);
		
	}
	
	@DeleteMapping("delete/{id}")
	public ResponseEntity<String> deleteQuestionById(@PathVariable int id) {
		return service.deleteQuestionById(id);
	}

	//generate
	
	@GetMapping("generate")
	public ResponseEntity<List<Integer>> getQuestionsForQuiz
	(@RequestParam String category, @RequestParam int numQ){
		return service.getQuestionsForQuiz(category, numQ);
	}
	
	//getQuestion {questionId}
	@PostMapping("getQuestions")
	public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(@RequestBody List<Integer> questionIds) {
		System.out.println(environment.getProperty("local.server.port"));
		return service.getQuestionsFromId(questionIds);
	}
	
	//getScore
	@PostMapping("getScore")
	public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses){
		return service.getScore(responses);
	}
	
}
