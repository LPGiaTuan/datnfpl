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
@Table(name = "order_details")
public class OrderDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String status;
	private BigDecimal total;
	private Integer quantity;
	private String photo;
	
	@ManyToOne
	@JoinColumn(name = "orders")
	private Orders orders;

	public Orders getOrders() {
		return orders;
	}

	public String getPhoto() {
		return photo;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public BigDecimal getTotal() {
		return total;
	}

	public String getStatus() {
		return status;
	}

	public String getName() {
		return name;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setTotal(BigDecimal total) {
		this.total = total;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	public void setOrders(Orders orders) {
		this.orders = orders;
	}
}
