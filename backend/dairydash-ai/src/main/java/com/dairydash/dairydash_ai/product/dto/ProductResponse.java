package com.dairydash.dairydash_ai.product.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse(
		Long id,
		String sku,
		String name,
		String description,
		BigDecimal price,
		String unit,
		Boolean active,
		Long category_id,
		String category_name,
		String brand,
		String barcode,
		String image_url,
		LocalDateTime createdAt
		) {

	
}
