package com.junyuan.jeopardy.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CategoryQuestionsDTO(
		@JsonProperty("questions")
		List<QuestionResponseDTO> questionResponseDTO
		) 
{
}