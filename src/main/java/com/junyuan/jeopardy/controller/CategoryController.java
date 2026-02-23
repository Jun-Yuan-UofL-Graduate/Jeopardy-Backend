package com.junyuan.jeopardy.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.junyuan.jeopardy.dto.CreateQuestionDTO;
import com.junyuan.jeopardy.dto.CreateCategoryDTO;
import com.junyuan.jeopardy.model.Category;
import com.junyuan.jeopardy.model.Question;
import com.junyuan.jeopardy.repository.CategoryRepository;
import com.junyuan.jeopardy.service.CategoryService;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/v1/")
public class CategoryController {

	
	private final CategoryService categoryService;
	
	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	@GetMapping("/categories")
	public List<Category> getAllCategoriess(){
		return categoryRepository.findAll();
	}
	
	@GetMapping("/categories/{id}")
	public CreateCategoryDTO getCategoryById(@PathVariable Long id) {
		return categoryService.getCategory(id);
	}
	
	@GetMapping("/categories/2/{id}")
	public Set<Question> getCategoryById2(@PathVariable Long id) {
		return categoryService.getCategory2(id);
	}
	
	@PostMapping("/categories")
	public Category createCategoryWithCatName(@RequestBody String categoryName) {
		return categoryService.createCategory(categoryName);
	}
	
	@PostMapping("/categories/createQuestion")
	public Category createQuestion(@RequestBody CreateQuestionDTO createQuestionDTO) {
		return categoryService.createQuestion(createQuestionDTO);
	}
	
	@DeleteMapping("/categories/{id}")
	public ResponseEntity<Map<String, Boolean>> deleteCategory(@PathVariable Long id){
		Category category = categoryRepository.findById(id).orElseThrow();
		categoryRepository.delete(category);
		Map<String, Boolean> response = new HashMap<>();
		response.put("deleted", Boolean.TRUE);
		return ResponseEntity.ok(response);
	}
	
	@DeleteMapping("/categories/{catId}/question/{id}")
	public ResponseEntity<Map<String, Boolean>> deleteQuestion(@PathVariable Long catId, @PathVariable Long id){
		Category category = categoryRepository.findById(catId).orElseThrow();
		Question question = category.getQuestions().stream().filter(c -> c.getId() == id).findFirst().orElseThrow();
		category.removeQuestion(question);
		categoryRepository.save(category);
		Map<String, Boolean> response = new HashMap<>();
		response.put("deleted", Boolean.TRUE);
		return ResponseEntity.ok(response);
	}
	
// The functions below are out-dated variants of the functions above
	
//	@PostMapping("/categories")
//	public Category createCategory(@RequestBody Category category) {
//		return categoryRepository.save(category);
//	}
	
//	@DeleteMapping("/questions/{id}")
//	public ResponseEntity<Map<String, Boolean>> deleteEmployee(@PathVariable Long id){
//		Question question = questionRepository.findById(id)
//				.orElseThrow(() -> new ResourceNotFoundException("Question does not exist with id: " + id));
//		questionRepository.delete(question);
//		Map<String, Boolean> response = new HashMap<>();
//		response.put("deleted", Boolean.TRUE);
//		return ResponseEntity.ok(response);
//	}
	
}
