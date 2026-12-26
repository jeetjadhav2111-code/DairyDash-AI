package com.dairydash.dairydash_ai.category.service;

import com.dairydash.dairydash_ai.category.entity.Category;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.dairydash.dairydash_ai.category.dto.*;
import com.dairydash.dairydash_ai.category.repository.CategoryRepository;


@Service
@Transactional
public class CategoryService {
	private final CategoryRepository repository;


	public CategoryService(CategoryRepository repository) {
		super();
		this.repository = repository;
	}

//	create the Category as Requirement Request Request
	public CategoryResponse create(CategoryRequest request) {
		String name = request.name().trim();
		
		if(repository.existsByNameIgnoreCase(name)) {
			throw new IllegalArgumentException("A category with this name already exists!");
		}
		
		Category category = new Category();
		category.setName(name);
		category.setDescription(request.description());
		category.setActive(request.active() == null || request.active());
		
		return toResponse(repository.save(category));
	}
	
//	Get All category as per Request which are Exist 
	@Transactional(readOnly = true)
	public List<CategoryResponse> getAll(){
		return repository.findAll()
				.stream()
				.map(this::toResponse)
				.toList();
	}
	
	
//	Get Category By Id Based on Requirement.
	@Transactional(readOnly = true)
	public CategoryResponse getById(Long id) {
		return toResponse(findCategory(id));
	}

//	Update The Category as Requirement
	public CategoryResponse update(Long id, CategoryRequest request) {
		Category category = findCategory(id);
		String name = request.name().trim();
		
		boolean nameChanged = !category.getName().equalsIgnoreCase(name);
		
		if(nameChanged && repository.existsByNameIgnoreCase(name)) {
			throw new IllegalArgumentException("A category with this name already exists!");
		}
		
		category.setName(name);
		category.setDescription(request.description());
		
		if(request.active() != null) {
			category.setActive(request.active());
		}
		
		return toResponse(repository.save(category));
	}
	
	
//	Delete category based on Request
	public void delete(Long id) {
		Category category = findCategory(id);
		category.setActive(false);
		repository.delete(category);
	}

	
//	Find the Specific Category
	private Category findCategory(Long id) {
		return repository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("Category not found: " + id));
	}
	
//	It is the User defined method which are create response.
	private CategoryResponse toResponse(Category category) {
		return new CategoryResponse(
				category.getId(),
				category.getName(),
				category.getDescription(),
				category.isActive(),
				category.getCreatedAt()
		);
	}
}