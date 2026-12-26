package com.dairydash.dairydash_ai.supplier.supplierController;

import jakarta.validation.Valid;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


import com.dairydash.dairydash_ai.supplier.dto.*;
import com.dairydash.dairydash_ai.supplier.service.SupplierService;


@RestController
@RequestMapping("/api/v1/suppliers")
public class SupplierController {


    private final SupplierService service;


    public SupplierController(SupplierService service) {
        this.service = service;
    }


    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SupplierResponse create(
            @Valid @RequestBody SupplierRequest request) {


        return service.create(request);
    }


    // SEARCH, FILTER AND PAGINATION
    @GetMapping
    public SupplierPageResponse getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Boolean active,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {


        return service.getAll(search, active, page, size);
    }


    // GET BY ID
    @GetMapping("/{id}")
    public SupplierResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }


    // UPDATE
    @PutMapping("/{id}")
    public SupplierResponse update(
            @PathVariable Long id,
            @Valid @RequestBody SupplierRequest request) {


        return service.update(id, request);
    }


    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}