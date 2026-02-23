package com.junyuan.jeopardy.service;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.junyuan.jeopardy.model.Question;
import com.junyuan.jeopardy.repository.QuestionRepository;

public class QuestionService {

	private final QuestionRepository questionRepository;
	
	public QuestionService(QuestionRepository questionRepository){
		this.questionRepository = questionRepository;
	}
	
//	@PostMapping("/questions")
//	public Question createQuestion(@RequestBody Question question) {
//		return questionRepository.save(question);
//	}

}
