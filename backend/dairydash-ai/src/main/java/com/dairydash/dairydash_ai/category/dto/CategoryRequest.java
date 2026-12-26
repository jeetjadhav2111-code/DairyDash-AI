package com.dairydash.dairydash_ai.category.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequest(
		@NotBlank(message = "Categories name must be Required")
		@Size(min = 3,max = 100,message = "name shouble be greater than 3 and less than 100")
		String name,
		String description,
		Boolean active) {
		

		
}
 	