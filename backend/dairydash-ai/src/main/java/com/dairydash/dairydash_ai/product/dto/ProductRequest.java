package com.dairydash.dairydash_ai.product.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ProductRequest(
		
		@NotBlank(message = "sku is required")
		@Size(max = 50,message = "Sku cannot be longer then 50 character")
		String sku,
		
		
		@NotBlank(message = "name is required")
		@Size(max = 150,message = "name cannot be longer then 150 character")
		String name,
		
		@Size(max= 500,message ="description cannot be longer then 500 character" )
		String description,
		
		@NotNull(message = "price is required")
		@DecimalMin(value = "0.00",message = "price cannot be negative")
		BigDecimal price,
		
		@NotBlank(message = "unit is required")
		@Size(max = 50,message = "unit  cannot be longer then 50 ")
		String unit,
		
		Boolean active,
		
		@NotNull(message = "Category id is required")
		Long category_id,
		
		@Size(max= 500,message ="Brand cannot be longer then 100 character" )
		String brand,
		@Size(max= 100,message ="barcode cannot be longer then 100 character" )
		String barcode,
		
		@Size(max= 1000,message ="image url  cannot be longer then 1000 character" )
		@Pattern(regexp = "^(https?://).+",message = "Image Start with the http or https")
		String image_url
		) {
	
}
