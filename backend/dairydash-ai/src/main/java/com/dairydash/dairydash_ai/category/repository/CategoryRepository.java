
package com.dairydash.dairydash_ai.category.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dairydash.dairydash_ai.category.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    boolean existsByNameIgnoreCase(String name);

}
