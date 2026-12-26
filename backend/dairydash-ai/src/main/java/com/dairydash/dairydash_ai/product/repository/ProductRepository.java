package com.dairydash.dairydash_ai.product.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.dairydash.dairydash_ai.product.entity.Product;

public interface ProductRepository  extends JpaRepository<Product, Long>,
JpaSpecificationExecutor<Product>
{

		Boolean existsBySkuIgnoreCase(String sku);
		Boolean existsByBarcodeIgnoreCase(String barcode);
		List<Product>findByCategory_Id(Long categoryId);
}
