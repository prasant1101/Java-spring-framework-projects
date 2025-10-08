package com.prasant.quizService.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.prasant.quizService.model.QuestionWrapper;
import com.prasant.quizService.model.Response;

@FeignClient("QUESTION-SERVICE")
public interface QuizInterface {

	//generate
	
		@GetMapping("question/generate")
		public ResponseEntity<List<Integer>> getQuestionsForQuiz
		(@RequestParam String category, @RequestParam int numQ);
		
		//getQuestion {questionId}
		@PostMapping("question/getQuestions")
		public ResponseEntity<List<QuestionWrapper>> getQuestionFromId(@RequestBody List<Integer> questionIds);
		
		//getScore
		@PostMapping("question/getScore")
		public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses);
}
