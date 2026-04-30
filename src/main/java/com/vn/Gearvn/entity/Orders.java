package com.vn.Gearvn.entity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;

@Entity
@Data
@Table(name = "orders")
public class Orders {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String fullname;
	private String phone;
	private String address;
	private String email;
	
	@Temporal(TemporalType.DATE)
	private Date date;
	private String method;
	
	@ManyToOne
	@JoinColumn(name = "users")
	private Users users;
	
	@OneToMany(mappedBy = "orders")
	private List<OrderDetails> orderDetails;

	public Long getId() {
		return id;
	}

	public String getFullname() {
		return fullname;
	}

	public String getPhone() {
		return phone;
	}

	public String getAddress() {
		return address;
	}

	public String getEmail() {
		return email;
	}

	public Date getDate() {
		return date;
	}

	public String getMethod() {
		return method;
	}

	public Users getUsers() {
		return users;
	}

	public List<OrderDetails> getOrderDetails() {
		return orderDetails;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setFullname(String fullname) {
		this.fullname = fullname;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public void setMethod(String method) {
		this.method = method;
	}

	public void setUsers(Users users) {
		this.users = users;
	}

	public void setOrderDetails(List<OrderDetails> orderDetails) {
		this.orderDetails = orderDetails;
	}
	// Phương thức tính tổng giá trị đơn hàng
	public BigDecimal getTotalAmount() {
		return this.orderDetails.stream()
				.map(OrderDetails::getTotal)  // Lấy tổng giá trị của từng chi tiết đơn hàng
				.reduce(BigDecimal.ZERO, BigDecimal::add);  // Cộng dồn tất cả giá trị
	}
}
