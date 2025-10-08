package com.prasant.quizApp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.prasant.quizApp.dao.QuestionRepo;
import com.prasant.quizApp.dao.QuizRepo;
import com.prasant.quizApp.model.Question;
import com.prasant.quizApp.model.QuestionWrapper;
import com.prasant.quizApp.model.Quiz;
import com.prasant.quizApp.model.Response;

@Service
public class QuizService {
	
	
	@Autowired
	QuizRepo repo;
	
	@Autowired
	QuestionRepo questionRepo;
	

	public ResponseEntity<String> createQuizByCategory(String category, int numQ, String qTitle) {
		
		Quiz quiz = new Quiz();
		quiz.setQuizTitle(qTitle);
		quiz.setQuestions(questionRepo.findRandomQuestionByCategory(category, numQ));
		
		repo.save(quiz);
		return new ResponseEntity<>("Quiz Created Successfully", HttpStatus.CREATED);
	}


	public ResponseEntity<List<QuestionWrapper>> getQuizById(int id) {
		Optional<Quiz> quiz= repo.findById(id);
		List<Question> questionFromDB = quiz.get().getQuestions();
		List<QuestionWrapper> questionsForQuiz = new ArrayList<>();
		
		for(Question q : questionFromDB) {
			QuestionWrapper qw = new QuestionWrapper(q.getId(),q.getQuestionTitle(), q.getOption1(), q.getOption2(), q.getOption3(), q.getOption4());
			questionsForQuiz.add(qw);
		}
		
		
		return new ResponseEntity<>(questionsForQuiz, HttpStatus.OK);
	}


	public ResponseEntity<Integer> calculateScore(int id, List<Response> responses) {
		Quiz quiz = repo.findById(id).get();
		List<Question> questions = quiz.getQuestions();
		int i = 0;
		int score = 0;
		for(Response response : responses ) {
			if(response.getRightAnswer().equals(questions.get(i).getRightAnswer()))
				score++;
			
			i++;
		}
		return new ResponseEntity<>(score, HttpStatus.OK);
	}


}
