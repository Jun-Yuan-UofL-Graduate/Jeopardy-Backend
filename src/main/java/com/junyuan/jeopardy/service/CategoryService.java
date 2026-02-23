package com.junyuan.jeopardy.service;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.junyuan.jeopardy.dto.CreateQuestionDTO;
import com.junyuan.jeopardy.dto.CategoryResponseDTO;
import com.junyuan.jeopardy.dto.CreateCategoryDTO;
import com.junyuan.jeopardy.dto.QuestionResponseDTO;
import com.junyuan.jeopardy.model.Category;
import com.junyuan.jeopardy.model.Question;
import com.junyuan.jeopardy.repository.CategoryRepository;

@Service
public class CategoryService {

	private final CategoryRepository categoryRepository;
	
	public CategoryService(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}
	
	public CreateCategoryDTO getCategory(Long id) {
		var category = categoryRepository.findById(id).orElseThrow();
		return new CreateCategoryDTO(
				new CategoryResponseDTO(
						category.getCatId(),
						category.getCatName()),
				category.getQuestions().stream()
				.map(question -> new QuestionResponseDTO(
						question.getId(),
						question.getQuestion(),
						question.getAnswer(),
						question.getBeginning(),
						question.getValue(),
						question.getQuestionType(),
						question.getQuestionSource()
						)).collect(Collectors.toList())
				);
	}
	
	public Set<Question> getCategory2(Long id) {
		var category = categoryRepository.findById(id).orElseThrow();
		return category.getQuestions();
	}
	
	public Category createCategory(String catName) {
		var category = new Category();
		category.setCatName(catName);
		return categoryRepository.save(category);
	}
	
	public Category createQuestion(CreateQuestionDTO createQuestionDTO) {
		Category category = categoryRepository.findById(createQuestionDTO.categoryId()).orElseThrow();
		Question question = new Question();
		question.setQuestion(createQuestionDTO.questionQuestion());
		question.setAnswer(createQuestionDTO.questionAnswer());
		question.setBeginning(createQuestionDTO.questionBeginning());
		question.setValue(createQuestionDTO.questionValue());
		question.setQuestionType(createQuestionDTO.questionType());
		question.setQuestionSource(createQuestionDTO.questionSource());
		question.setCategory(category);
		
		category.getQuestions().add(question);
		return categoryRepository.save(category);
	}
}
