package com.vn.Gearvn.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vn.Gearvn.entity.Cart;
import com.vn.Gearvn.entity.Products;
import com.vn.Gearvn.entity.Users;
import com.vn.Gearvn.repository.CartRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CartService {
	@Autowired
	private CartRepository cartRepository;

	public List<Cart> findAll() {
		return cartRepository.findAll();
	}

	public List<Cart> findAllByUsername(Users users) {
		return cartRepository.findAllByUsers(users);
	}

	public Cart findAllByUserAndProduct(Users users, Products products) {
		return cartRepository.findByUsersAndProducts(users, products);
	}

	public void save(Cart cart) {
		cartRepository.save(cart);
	}

	public void deleteById(Long id) {
		cartRepository.deleteById(id);
	}

	public Cart findById(Long id) {
		return cartRepository.findById(id).get();
	}

	// ✅ THÊM MỚI: Tìm các sản phẩm theo danh sách ID và người dùng
	public List<Cart> findByUsersAndProductIds(Users user, List<Long> productIds) {
		return cartRepository.findByUsersAndProductIds(user, productIds);
	}
	// Thêm vào cuối class CartService
	public void delete(Cart cart) {
		cartRepository.delete(cart);
	}

}
