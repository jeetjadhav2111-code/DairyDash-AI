package com.dairydash.dairydash_ai.supplier.supplierRepository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.dairydash.dairydash_ai.supplier.entity.Supplier;
import java.util.Optional;
public interface SupplierRepository extends JpaRepository<Supplier, 
Long>,JpaSpecificationExecutor<Supplier> {
	

    boolean existsBySupplierCodeIgnoreCase(String supplierCode);
    boolean existsByGstNumberIgnoreCase(String gstNumber);
    Optional<Supplier>findByGstNumberIgnoreCase(String gstNumber);

}
