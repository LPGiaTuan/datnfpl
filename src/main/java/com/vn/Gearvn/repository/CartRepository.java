package com.vn.Gearvn.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.vn.Gearvn.entity.Cart;
import com.vn.Gearvn.entity.Products;
import com.vn.Gearvn.entity.Users;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
	List<Cart> findAllByUsers(Users users);
	Cart findByUsersAndProducts(Users users, Products products);
	List<Cart> findByUsers(Users users);
	@Query("SELECT c FROM Cart c WHERE c.users = :user AND c.products.id IN :productIds")
	List<Cart> findByUsersAndProductIds(@Param("user") Users user, @Param("productIds") List<Long> productIds);

}
