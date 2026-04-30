package com.vn.Gearvn.entity;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "Cart")
public class Cart {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private BigDecimal price;
	private Integer quantity;
	private BigDecimal total;
	private String photo;
	
	@ManyToOne
	@JoinColumn(name = "products")
	private Products products;
	
	@ManyToOne
	@JoinColumn(name = "users")
	private Users users;

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public BigDecimal getTotal() {
		return total;
	}

	public String getPhoto() {
		return photo;
	}

	public Products getProducts() {
		return products;
	}

	public Users getUsers() {
		return users;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public void setTotal(BigDecimal total) {
		this.total = total;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	public void setProducts(Products products) {
		this.products = products;
	}

	public void setUsers(Users users) {
		this.users = users;
	}
}