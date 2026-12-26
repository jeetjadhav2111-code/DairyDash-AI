package com.dairydash.dairydash_ai.product.service;

import java.util.List;
import org.springframework.data.domain.*;
import org.hibernate.query.SortDirection;
import org.springframework.boot.data.autoconfigure.web.DataWebProperties.Sort;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import com.dairydash.dairydash_ai.category.entity.Category;
import com.dairydash.dairydash_ai.category.repository.CategoryRepository;
import com.dairydash.dairydash_ai.product.dto.ProductPageResponse;
import com.dairydash.dairydash_ai.product.dto.ProductRequest;
import com.dairydash.dairydash_ai.product.dto.ProductResponse;
import com.dairydash.dairydash_ai.product.entity.Product;
import com.dairydash.dairydash_ai.product.repository.ProductRepository;
@Service
//use for 
@Transactional
public class ProductService {
		
	private final ProductRepository productRepository;
	private final CategoryRepository categoryRepository;
	
	
	public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
		super();
		this.productRepository = productRepository;
		this.categoryRepository = categoryRepository;
	}

//	create new product for Request
	
	public ProductResponse create(ProductRequest request) {
		
		String sku = request.sku().trim();
		
		if(productRepository.existsBySkuIgnoreCase(sku)) {
			throw new IllegalArgumentException("This product is already exist3") ;
		}
		
		Product product = new Product();	
//	
	applyReuest(product,request,sku);
	return toResponse(productRepository.save(product));
	
	}	
	
//	Get all Product
//	
//	@Transactional(readOnly = true)
//	 public List<ProductResponse>getAll(Long categoryId){
//		List<Product>products = categoryId == null?productRepository.findAll():productRepository.findByCategory_Id(categoryId);
//		return products.stream().map(this::toResponse).toList();
//		
//	}
	
//	Get All product with sorted,mapping and pagination as user Request
	
	@Transactional(readOnly = true)
	public ProductPageResponse searchProduct(
			String search,
			Long categoryId,
			Boolean active,
			Integer page,
			Integer size,
			String sortBy,
			String direction
			) {
			
//			Validated page as a user  Request
		if(page < 0) {
			throw new IllegalArgumentException("Page number CAnnot Be Negative");
		}
		
		if(size<1 || size > 100) {
			throw new IllegalArgumentException("Page Size Must be less then 1 and Greater then 100");
			
		}
//		sort fields as a user Request
		
		List<String> allowedSortFields = List.of("id","name","sku","price","createdAt");
		if(!allowedSortFields.contains(sortBy)) {
			throw new IllegalArgumentException("Invalid Sort Value. Allowed: "+allowedSortFields);
			
		}
		org.springframework.data.domain.Sort.Direction sortDirection;
		
		try {
			sortDirection = org.springframework.data.domain.Sort.Direction.fromString(direction);
		} catch (IllegalArgumentException e) {
			throw new IllegalArgumentException("Direction Must Be 'asc' or 'desc' ");
		}
		
		Pageable pageable = PageRequest.of(page, size ,org.springframework.data.domain.Sort.by(sortDirection,sortBy));
		
		Specification<Product> specification = (root,querry,criteriaBuilder)->
		criteriaBuilder.conjunction();
		
//		Search Product Name as user Request
		
		if(search != null && !search.isBlank()) {
			String pattern = "%" + search.trim().toLowerCase() + "%";
			Specification<Product> searchSpec = (root,query,cb)-> cb.or(
					cb.like(cb.lower(root.get("name")),pattern),
						cb.like(cb.lower(root.get("sku")),pattern)
					
					);
					specification = specification.and(searchSpec);
		}
		
//		filter By Category as user Request
		
		if(categoryId != null) {
			
			Specification<Product> categorySpec = (root,query,cb)-> cb.equal(
					root.get("category").get("id"),
					categoryId
				
				);
			specification = specification.and(categorySpec);
		}
//		filter by Active a Request
		
	if(active != null) {
			
			Specification<Product> activeSpec = (root,query,cb)-> cb.equal(
					root.get("active"),
					active
				
				);
			specification = specification.and(activeSpec);
		}
	
//	pagenation page as Request
	
	Page<Product> result = productRepository.findAll(specification,pageable);
	
	List<ProductResponse> products = result.getContent()
			.stream().map(this::toResponse).toList();
	return new ProductPageResponse(products,result.getNumber(),result.getSize(),result.getTotalElements()
			,result.getTotalPages(),result.isFirst(),result.isLast());
		
	}
	
	
	
//	Get By Id as user Request
	
	@Transactional(readOnly = true)
	public ProductResponse getById(Long id) {
		
		return toResponse(findProduct(id));
		
	}
//	Update the product as user Request
	
	public ProductResponse update(Long id,ProductRequest request) {
			Product product = findProduct(id);
			String sku = request.sku().trim();
			Boolean skuChanged = !product.getSku().equalsIgnoreCase(sku);
			
			if(skuChanged && productRepository.existsBySkuIgnoreCase(sku)) {
				throw new IllegalArgumentException("Product with this sku already exist");
			}
			applyReuest(product,request,sku);
			return toResponse(productRepository.save(product));
	}
	
	
//	Delete the product as user Request
	
	public void delete(Long id) {
		Product product = findProduct(id);
		productRepository.delete(product);
	}
	
	private void applyReuest(Product product,ProductRequest request,String sku) {
		Category category = categoryRepository.findById(request.category_id())
				.orElseThrow(()-> new IllegalArgumentException("Category not found : " + request.category_id())
				);
		if(!category.isActive()) {
			throw new IllegalArgumentException("Category is not active ");
		}
		product.setSku(sku);
		product.setName(request.name().trim());
		product.setDescription(request.description());
		product.setBrand(request.brand());
		product.setImage_url(request.image_url());
		
		String barcode = request.barcode();
		
		if(barcode != null && !barcode.isBlank()) {
			barcode.trim();
			boolean barcodeChanged = product.getBarcode()==null ||
					!product.getBarcode().equalsIgnoreCase(barcode);
			
			if(barcodeChanged && productRepository.existsByBarcodeIgnoreCase(barcode)) {
				throw new IllegalArgumentException("Product with this Barcode Product Already Exists");
			}
		}
		product.setBarcode(barcode == null || barcode.isBlank()?null:barcode);
		product.setPrice(request.price());
		product.setUnit(request.unit().trim());
		product.setCategory(category);
		
		if(request.active() != null) {
			product.setActive(request.active());
		}
		else if(product.getId() == null ) {
			product.setActive(true);
		}
		
	}

	private Product findProduct(Long id) {
		return productRepository.findById(id)
				.orElseThrow(()-> new IllegalArgumentException("Product not found  " + id));
	}
	private ProductResponse toResponse(Product product) {
		return new ProductResponse(
				product.getId(),
				product.getSku(),
				product.getName(),
				product.getDescription(),
				product.getPrice(),
				product.getUnit(),
				product.isActive(),
				product.getCategory().getId(),
				product.getCategory().getName(),
				product.getBrand(),
				product.getBarcode(),
				product.getImage_url(),
				product.getCreatedAt()
				);
	}
//	reuse
	public ProductPageResponse getCustomerCatalog(
			String search,
			Long categoryId,
			int page,
			int size,
			String sortBy,
			String direction
			) {
		return searchProduct(search, categoryId, true, page, size, sortBy, direction);
	}
}
