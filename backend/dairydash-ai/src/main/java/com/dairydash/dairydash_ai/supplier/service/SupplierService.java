package com.dairydash.dairydash_ai.supplier.service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import com.dairydash.dairydash_ai.product.entity.Product;
import com.dairydash.dairydash_ai.product.repository.ProductRepository;
import com.dairydash.dairydash_ai.supplier.dto.*;
import com.dairydash.dairydash_ai.supplier.entity.Supplier;
import com.dairydash.dairydash_ai.supplier.supplierRepository.*;


@Service
@Transactional
public class SupplierService {


    private final SupplierRepository supplierRepository;
    private final ProductRepository productRepository;


    public SupplierService(
            SupplierRepository supplierRepository,
            ProductRepository productRepository) {
        this.supplierRepository = supplierRepository;
        this.productRepository = productRepository;
    }


    // CREATE SUPPLIER
    public SupplierResponse create(SupplierRequest request) {


        String code = request.supplierCode().trim();


        if (supplierRepository.existsBySupplierCodeIgnoreCase(code)) {
            throw new IllegalArgumentException(
                "Supplier code already exists"
            );
        }


        String gst = normalizeGst(request.gstNumber());


        validateGst(gst, null);


        Supplier supplier = new Supplier();


        applyRequest(supplier, request, code, gst);


        return toResponse(supplierRepository.save(supplier));
    }


    // GET SUPPLIERS WITH SEARCH, FILTER AND PAGINATION
    @Transactional(readOnly = true)
    public SupplierPageResponse getAll(
            String search,
            Boolean active,
            int page,
            int size) {


        if (page < 0) {
            throw new IllegalArgumentException(
                "Page cannot be negative"
            );
        }


        if (size < 1 || size > 100) {
            throw new IllegalArgumentException(
                "Size must be between 1 and 100"
            );
        }


        Pageable pageable = PageRequest.of(
            page,
            size,
            Sort.by(Sort.Direction.DESC, "id")
        );


        Specification<Supplier> specification =
            (root, query, cb) -> cb.conjunction();


        if (search != null && !search.isBlank()) {


            String pattern =
                "%" + search.trim().toLowerCase() + "%";


            Specification<Supplier> searchSpec =
                (root, query, cb) -> cb.or(
                    cb.like(
                        cb.lower(root.get("companyName")),
                        pattern
                    ),
                    cb.like(
                        cb.lower(root.get("supplierCode")),
                        pattern
                    ),
                    cb.like(
                        cb.lower(root.get("contactPerson")),
                        pattern
                    ),
                    cb.like(
                        cb.lower(root.get("city")),
                        pattern
                    )
                );


            specification = specification.and(searchSpec);
        }


        if (active != null) {


            Specification<Supplier> activeSpec =
                (root, query, cb) ->
                    cb.equal(root.get("active"), active);


            specification = specification.and(activeSpec);
        }


        Page<Supplier> result =
            supplierRepository.findAll(specification, pageable);


        List<SupplierResponse> content =
            result.getContent()
                .stream()
                .map(this::toResponse)
                .toList();


        return new SupplierPageResponse(
            content,
            result.getNumber(),
            result.getSize(),
            result.getTotalElements(),
            result.getTotalPages(),
            result.isFirst(),
            result.isLast()
        );
    }


    // GET SUPPLIER BY ID
    @Transactional(readOnly = true)
    public SupplierResponse getById(Long id) {
        return toResponse(findSupplier(id));
    }


    // UPDATE SUPPLIER
    public SupplierResponse update(
            Long id,
            SupplierRequest request) {


        Supplier supplier = findSupplier(id);


        String code = request.supplierCode().trim();


        if (!supplier.getSupplierCode().equalsIgnoreCase(code)
                && supplierRepository.existsBySupplierCodeIgnoreCase(code)) {
            throw new IllegalArgumentException(
                "Supplier code already exists"
            );
        }


        String gst = normalizeGst(request.gstNumber());


        validateGst(gst, id);


        applyRequest(supplier, request, code, gst);


        return toResponse(supplierRepository.save(supplier));
    }


    // DELETE SUPPLIER
    public void delete(Long id) {
        Supplier supplier = findSupplier(id);
        supplierRepository.delete(supplier);
    }


    // ASSIGN PRODUCTS AND UPDATE SUPPLIER DETAILS
    private void applyRequest(
            Supplier supplier,
            SupplierRequest request,
            String code,
            String gst) {


        supplier.setSupplierCode(code);
        supplier.setCompanyName(request.companyName().trim());
        supplier.setContactPerson(request.contactPerson());
        supplier.setEmail(request.email());
        supplier.setPhone(request.phone().trim());
        supplier.setGstNumber(gst);
        supplier.setAddress(request.address());
        supplier.setCity(request.city());
        supplier.setState(request.state());
        supplier.setPincode(request.pincode());


        if (request.active() != null) {
            supplier.setActive(request.active());
        } else if (supplier.getId() == null) {
            supplier.setActive(true);
        }


        Set<Long> ids = request.productIds() == null
            ? Set.of()
            : request.productIds();


        Set<Product> products = ids.stream()
            .map(productId ->
                productRepository.findById(productId)
                    .orElseThrow(() ->
                        new IllegalArgumentException(
                            "Product not found: " + productId
                        )
                    )
            )
            .collect(Collectors.toSet());


        supplier.setProducts(products);
    }


//    private void validateGst(String gst, Long currentId) {
//
//
//        if (gst == null) {
//            return;
//        }
//
//
//        boolean exists =
//            supplierRepository.existsByGstNumberIgnoreCase(gst);
//
//
//        if (exists) {
//            boolean belongsToCurrentSupplier =
//                currentId != null
//                && supplierRepository.findAll().stream()
//                    .anyMatch(s ->
//                        s.getId().equals(currentId)
//                        && gst.equalsIgnoreCase(s.getGstNumber())
//                    );
//
//
//            if (!belongsToCurrentSupplier) {
//                throw new IllegalArgumentException(
//                    "GST number already exists"
//                );
//            }
//        }
//    }
//

    private void validateGst(String gst, Long currentId) {


        if (gst == null) {
            return;
        }
        
        supplierRepository.findByGstNumberIgnoreCase(gst)
        .ifPresent(existing->{
        	if(!existing.getId().equals(currentId)) {
        		throw new IllegalArgumentException("This Gst Number Already Exists");
        	}
        });

     
    }

    private String normalizeGst(String gst) {
        if (gst == null || gst.isBlank()) {
            return null;
        }


        return gst.trim().toUpperCase();
    }


    private Supplier findSupplier(Long id) {
        return supplierRepository.findById(id)
            .orElseThrow(() ->
                new IllegalArgumentException(
                    "Supplier not found: " + id
                )
            );
    }


    private SupplierResponse toResponse(Supplier supplier) {


        List<Long> productIds = supplier.getProducts()
            .stream()
            .map(Product::getId)
            .toList();


        List<String> productNames = supplier.getProducts()
            .stream()
            .map(Product::getName)
            .toList();


        return new SupplierResponse(
            supplier.getId(),
            supplier.getSupplierCode(),
            supplier.getCompanyName(),
            supplier.getContactPerson(),
            supplier.getEmail(),
            supplier.getPhone(),
            supplier.getGstNumber(),
            supplier.getAddress(),
            supplier.getCity(),
            supplier.getState(),
            supplier.getPincode(),
            supplier.isActive(),
            productIds,
            productNames,
            supplier.getCreatedAt()
        );
    }
}