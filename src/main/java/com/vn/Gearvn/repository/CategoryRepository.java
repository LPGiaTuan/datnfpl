package com.vn.Gearvn.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vn.Gearvn.entity.Categories;

@Repository
public interface CategoryRepository extends JpaRepository<Categories, String> {
	Optional<Categories> findByName(String name);
	void deleteByName(String name);
}
