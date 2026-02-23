package com.junyuan.jeopardy.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CategoryResponseDTO(
		@JsonProperty("id")
		Long id,

		@JsonProperty("category_name")
		String name
		)
{
}
