package com.vn.Gearvn.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vn.Gearvn.entity.Categories;
import com.vn.Gearvn.repository.CategoryRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CategoryService {
	@Autowired
	private CategoryRepository categoryRepository;

	public List<Categories> findAll() {
		return categoryRepository.findAll();
	}

	public Categories findByName(String name) {
		return categoryRepository.findByName(name).orElse(null);
	}

	public void save(Categories categories) {
		categoryRepository.save(categories);
	}

	public void deleteByName(String name) {
		categoryRepository.deleteByName(name);
	}
}
