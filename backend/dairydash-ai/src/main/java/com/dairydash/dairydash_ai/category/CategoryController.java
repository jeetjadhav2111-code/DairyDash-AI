package com.dairydash.dairydash_ai.category;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.dairydash.dairydash_ai.category.repository.*;
import com.dairydash.dairydash_ai.category.dto.CategoryRequest;
import com.dairydash.dairydash_ai.category.dto.CategoryResponse;
import com.dairydash.dairydash_ai.category.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {
		private final CategoryService service;

		public CategoryController(CategoryService service) {
			super();
			this.service = service;
		}
		
//		Create category
		@PostMapping
		@ResponseStatus(HttpStatus.CREATED)
		public CategoryResponse create(@Valid @RequestBody CategoryRequest request) {
			return service.create(request);
		}
		
//		get all  category
		
		@GetMapping
		public List<CategoryResponse> getAll(){
			return service.getAll();
		}
		
//		Get id based category
		@GetMapping("/{id}")
		public CategoryResponse getCategoryResponse(@PathVariable  Long id) {
			return service.getById(id);
		}
		
//		for category update 
		@PutMapping("/{id}")
		public CategoryResponse update( @PathVariable Long id,@Valid @RequestBody CategoryRequest request) {
			return service.update(id, request);
		}
		
		
//		For category delete
		@DeleteMapping("/{id}")
		@ResponseStatus(HttpStatus.NO_CONTENT)
		public void delete(@PathVariable Long id) {
			service.delete(id);
		}
		
}
