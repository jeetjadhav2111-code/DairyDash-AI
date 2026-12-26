package com.dairydash.dairydash_ai.product.dto;

import java.util.List;

import com.dairydash.dairydash_ai.product.entity.Product;

public record ProductPageResponse(
		List<ProductResponse> content,
		int page ,
		int size,
		long totalElement,
		int totalPages,
		boolean first,
		boolean last
		){

}
