package com.vn.Gearvn.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vn.Gearvn.entity.Products;

@Repository
public interface ProductRepository extends JpaRepository<Products, Long> {
	List<Products> findByCategories_Name(String name);
	List<Products> findByNameContainingIgnoreCase(String name);
	boolean existsByName(String name);
}
