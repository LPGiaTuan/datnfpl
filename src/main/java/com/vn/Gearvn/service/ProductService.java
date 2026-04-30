package com.vn.Gearvn.service;

import java.io.File;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.vn.Gearvn.entity.Categories;
import com.vn.Gearvn.entity.Products;
import com.vn.Gearvn.repository.CategoryRepository;
import com.vn.Gearvn.repository.ProductRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ProductService {
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private CategoryRepository categoryRepository;
	
	@Autowired
	private UploadService uploadService;

	public List<Products> findAll() {
		return productRepository.findAll();
	}
	
	public List<Products> findByCategories(String categoriesName) {
        return productRepository.findByCategories_Name(categoriesName);
    }

	public List<Products> findByName(String name) {
		return productRepository.findByNameContainingIgnoreCase(name);
	}

	public Products findById(Long id) {
		return productRepository.findById(id).get();
	}

	public boolean existsByName(String name) {
		return productRepository.existsByName(name);
	}

	public void save(Products product) {
	    if (product.getId() != null) {
	        throw new RuntimeException("Product already exists");
	    }

	    Products products = new Products();
	    products.setName(product.getName());
	    products.setPrice(product.getPrice());
	    products.setQuantity(product.getQuantity());
	    products.setPhoto(product.getPhoto());
	    products.setStatus(product.getStatus() != null ? product.getStatus() : false);
	    products.setDescription(product.getDescription());

	    if (product.getCategories() == null || product.getCategories().getName() == null) {
	        throw new RuntimeException("Category is required");
	    }

	    Categories category = categoryRepository.findByName(product.getCategories().getName())
	        .orElseThrow(() -> new RuntimeException("Category not found"));
	    products.setCategories(category);

	    productRepository.save(products);
	}

	public void delete(Long id) {
		productRepository.deleteById(id);
	}

	public void update(Long id, Products product, MultipartFile photo) {
	    Products existingProduct = productRepository.findById(id)
	        .orElseThrow(() -> new RuntimeException("Product not found"));

	    existingProduct.setName(product.getName());
	    existingProduct.setPrice(product.getPrice());
	    existingProduct.setQuantity(product.getQuantity());
	    existingProduct.setDescription(product.getDescription());
	    existingProduct.setStatus(product.getStatus() != null ? product.getStatus() : false);

	    if (product.getCategories() != null && product.getCategories().getName() != null) {
	        Categories category = categoryRepository.findByName(product.getCategories().getName())
	            .orElseThrow(() -> new RuntimeException("Category not found"));
	        existingProduct.setCategories(category);
	    }

	    if (photo != null && !photo.isEmpty()) {
	        String uploadDir = System.getProperty("user.dir") + "/upload/product/";
	        
	        if (existingProduct.getPhoto() != null) {
	            File oldFile = new File(uploadDir + existingProduct.getPhoto());
	            if (oldFile.exists()) {
	                oldFile.delete();
	            }
	        }

	        File saveFile = uploadService.save(photo, "product");
	        existingProduct.setPhoto(saveFile.getName());
	    }

	    productRepository.save(existingProduct);
	}
}
