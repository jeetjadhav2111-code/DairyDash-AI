package com.dairydash.dairydash_ai.product.controller;

import java.security.Provider.Service;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.dairydash.dairydash_ai.product.dto.ProductRequest;
import com.dairydash.dairydash_ai.product.dto.ProductResponse;
import com.dairydash.dairydash_ai.product.entity.Product;
import com.dairydash.dairydash_ai.product.service.ProductService;

import jakarta.validation.Valid;
import com.dairydash.dairydash_ai.product.dto.*;
@RestController
@RequestMapping("/api/v1/products")
public class Controller {
		
		private ProductService service;

		public Controller(ProductService service) {
			super();
			this.service = service;
		}
		
//		create prod
		@PostMapping
		@ResponseStatus(HttpStatus.CREATED)
		public ProductResponse create(@Valid @RequestBody ProductRequest request ) {
			return service.create(request);
		}
		
//		GetAll Products
		@GetMapping
		public ProductPageResponse getAll(
				
				@RequestParam(required = false) String search,
				@RequestParam(required =  false) Long categoryId,
				@RequestParam(required = false)	Boolean active,
				@RequestParam(defaultValue = "0") int page,
			    @RequestParam(defaultValue = "10")	int size,
				@RequestParam(defaultValue = "createdAt") String sortBy,
				@RequestParam(defaultValue = "desc") String direction
				){
			return service.searchProduct(search, categoryId, active, page, size, sortBy, direction);
		}
		
		@GetMapping("/{id}")
		public ProductResponse getBYId(@PathVariable Long id) {
			return service.getById(id);
		}
		
		@PutMapping("/{id}")
		public ProductResponse update(@PathVariable Long id,@Valid @RequestBody ProductRequest request) {
			return service.update( id,  request);
		}
		
		
		@DeleteMapping("/{id}")
		@ResponseStatus(HttpStatus.NO_CONTENT)
		public void  delete(@PathVariable Long id) {
			service.delete(id);
		}
		
		@GetMapping("/catalog")
		public ProductPageResponse  getCustomerCatalog(
				@RequestParam(required = false)
				String search,
				@RequestParam(required = false) 
				Long categoryId,
				@RequestParam(defaultValue = "0")
				int page,
				@RequestParam(defaultValue = "0")
				int size,
				@RequestParam(defaultValue = "name")
				String sortBy,
				@RequestParam(defaultValue = "asc")
				String direction
				) {
			return service.getCustomerCatalog(search, categoryId, page, size, sortBy, direction);
		}
}
