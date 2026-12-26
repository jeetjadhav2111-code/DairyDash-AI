package com.dairydash.dairydash_ai.category.dto;
import java.time.*;

public record CategoryResponse(
		
		Long id ,
		String name ,
		String description,
		boolean active,
		LocalDateTime created_at) {
		
}
