package com.prasant.quizService.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.prasant.quizService.dao.QuizRepo;
import com.prasant.quizService.feign.QuizInterface;
import com.prasant.quizService.model.QuestionWrapper;
import com.prasant.quizService.model.Quiz;
import com.prasant.quizService.model.Response;

@Service
public class QuizService {
	
	
	@Autowired
	QuizRepo repo;
	
	@Autowired
	QuizInterface quizInterface;
	
	

	public ResponseEntity<String> createQuizByCategory(String category, int numQ, String qTitle) {
		List<Integer> questions = quizInterface.getQuestionsForQuiz(category, numQ).getBody();
		Quiz quiz = new Quiz();
		quiz.setQuizTitle(qTitle);
		quiz.setQuestionsIds(questions);
		repo.save(quiz);
		return new ResponseEntity<>("Quiz Created Successfully", HttpStatus.CREATED);
	}


	public ResponseEntity<List<QuestionWrapper>> getQuizById(int id) {
		Quiz quiz= repo.findById(id).get();
		List<Integer> questionIds= quiz.getQuestionsIds();
		ResponseEntity<List<QuestionWrapper>> questionsForQuiz = quizInterface.getQuestionFromId(questionIds);
//		
//		for(Question q : questionFromDB) {
//			QuestionWrapper qw = new QuestionWrapper(q.getId(),q.getQuestionTitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
//			questionsForQuiz.add(qw);
//		}
		return questionsForQuiz;
	}


	public ResponseEntity<Integer> calculateScore(int id, List<Response> responses) {

	ResponseEntity<Integer> score =	quizInterface.getScore(responses);
		return score;
	}


}
