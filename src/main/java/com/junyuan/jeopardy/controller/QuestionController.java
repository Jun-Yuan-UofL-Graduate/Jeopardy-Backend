package com.junyuan.jeopardy.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.junyuan.jeopardy.exception.ResourceNotFoundException;
import com.junyuan.jeopardy.model.Category;
import com.junyuan.jeopardy.model.Question;
import com.junyuan.jeopardy.repository.CategoryRepository;
import com.junyuan.jeopardy.repository.QuestionRepository;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/v1/")
public class QuestionController {
	
	@Autowired
	private QuestionRepository questionRepository;
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	@GetMapping("/questions")
	public List<Question> getAllQuestions(){
		return questionRepository.findAll();
	}
	
	@GetMapping("/questions/{id}")
	public ResponseEntity<Question> getQuestionById(@PathVariable Long id) {
		Question question = questionRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Question does not exist with id: " + id));
		return ResponseEntity.ok(question);
	}
	
	@PutMapping("/questions/{id}")
	public ResponseEntity<Question> updateQuestion(@PathVariable Long id, @RequestBody Question questionDetails){
		Question question = questionRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Question does not exist with id: " + id));
		question.setQuestion(questionDetails.getQuestion());
		question.setAnswer(questionDetails.getAnswer());
		question.setBeginning(questionDetails.getBeginning());
		question.setValue(questionDetails.getValue());
		question.setQuestionType(questionDetails.getQuestionType());
		question.setQuestionSource(questionDetails.getQuestionSource());
		
		Question updatedQuestion = questionRepository.save(question);
		return ResponseEntity.ok(updatedQuestion);		
	}
	
// The functions below are currently unused, kept in case

//	@GetMapping("/questions/categories/{categoryId}")
//	public List<Question> getQuestionByCategory(@PathVariable Long categoryId){
//	return questionRepository.findByCatId(categoryId);
//		Category category = categoryRepository.findById(categoryId).get();
//		Question question = questionRepository.
//	}
	
//	@PostMapping("/questions")
//	public Question createQuestion(@RequestBody Question question) {
//		return questionRepository.save(question);
//	}
	
//	@PutMapping("/questions/{questionId}/categories/{categoryId}")
//	public Question addQuestionToCategory(
//		@RequestBody Question question
//			@PathVariable Long categoryId,
//			@PathVariable Long questionId
//			) {
//		Category category = categoryRepository.findById(categoryId).get();
//		Question question = questionRepository.findById(questionId).get();
//		question.assignCategory(category);
//		return questionRepository.save(question);
//	}
	
//	@DeleteMapping("/questions/{id}")
//	public ResponseEntity<Map<String, Boolean>> deleteQuestion(@PathVariable Long id){
//		Question question = questionRepository.findById(id)
//				.orElseThrow(() -> new ResourceNotFoundException("Question does not exist with id: " + id));
//		questionRepository.delete(question);
//		Map<String, Boolean> response = new HashMap<>();
//		response.put("deleted", Boolean.TRUE);
//		return ResponseEntity.ok(response);
//	}
	
}
