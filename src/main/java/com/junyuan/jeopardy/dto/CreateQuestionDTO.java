package com.junyuan.jeopardy.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CreateQuestionDTO(
		@JsonProperty("question")
		String questionQuestion,
		
		@JsonProperty("answer")
		String questionAnswer,
		
		@JsonProperty("beginning")
		String questionBeginning,
		
		@JsonProperty("value")
		Long questionValue,
		
		@JsonProperty("questionType")
		String questionType,
		
		@JsonProperty("questionSource")
		String questionSource,
		
		@JsonProperty("categoryId")
		Long categoryId
		) 
{

}
