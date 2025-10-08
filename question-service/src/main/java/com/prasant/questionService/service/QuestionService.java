package com.prasant.questionService.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.prasant.questionService.dao.QuestionRepo;
import com.prasant.questionService.model.Question;
import com.prasant.questionService.model.QuestionWrapper;
import com.prasant.questionService.model.Response;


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

	public ResponseEntity<List<Integer>> getQuestionsForQuiz(String category, int numQ) {
		List<Integer> questions = repo.findRandomQuestionByCategory(category, numQ);
		return new ResponseEntity<>(questions, HttpStatus.CREATED);
	}

	public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {
		List<QuestionWrapper> wrappers = new ArrayList<>();
		List<Question> questions = new ArrayList<>();
		
		for(Integer id : questionIds) {
			questions.add(repo.findById(id).get());
		}
		
		for(Question question : questions) {
			QuestionWrapper wrapper = new QuestionWrapper();
			wrapper.setId(question.getId());
			wrapper.setQuestionTitle(question.getQuestionTitle());
			wrapper.setOption1(question.getOption1());
			wrapper.setOption2(question.getOption2());
			wrapper.setOption3(question.getOption3());
			wrapper.setOption4(question.getOption4());
			
			wrappers.add(wrapper);
		}
		
		
		
		return new ResponseEntity<>(wrappers, HttpStatus.OK);
	}

	public ResponseEntity<Integer> getScore(List<Response> responses) {
		
		int correctAnswer = 0;
		
		for(Response response: responses) {
		Question question = repo.findById(response.getId()).get();
		
		if(response.getResponse().equals(question.getRightAnswer()))
			correctAnswer++;
		
		}
		
		return new ResponseEntity<>(correctAnswer, HttpStatus.OK);
	}

}
