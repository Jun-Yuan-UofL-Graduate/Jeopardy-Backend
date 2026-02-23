package com.junyuan.jeopardy.dto;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;

public record CreateCategoryDTO(
		@JsonProperty
		CategoryResponseDTO category,
		
		@JsonProperty("questions")
		List<QuestionResponseDTO> questions
) {
}
