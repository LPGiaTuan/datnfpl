package com.vn.Gearvn.entity;

import java.math.BigDecimal;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "products")
public class Products {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private BigDecimal price;
	private Integer quantity;
	private String photo;
	private Boolean status;
	private String description;
	
	@OneToMany(mappedBy = "products")
	private List<Cart> carts;
	
	@ManyToOne
	@JoinColumn(name = "category")
	private Categories categories;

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

	public String getPhoto() {
		return photo;
	}

	public Boolean getStatus() {
		return status;
	}

	public String getDescription() {
		return description;
	}

	public List<Cart> getCarts() {
		return carts;
	}

	public Categories getCategories() {
		return categories;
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

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setCarts(List<Cart> carts) {
		this.carts = carts;
	}

	public void setCategories(Categories categories) {
		this.categories = categories;
	}
}
