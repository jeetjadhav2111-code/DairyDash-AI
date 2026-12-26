package com.dairydash.dairydash_ai.supplier.dto;

import java.util.List;

public record SupplierPageResponse(
		List<SupplierResponse> content,
		int page,
		int size,
		long totalElements,
		int totalPage,
		boolean first,
		boolean last
		) {
	
		
}
