package com.vn.Gearvn.service;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.temporal.UnsupportedTemporalTypeException;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vn.Gearvn.entity.OrderDetails;
import com.vn.Gearvn.entity.Orders;
import com.vn.Gearvn.entity.Users;
import com.vn.Gearvn.repository.OrderDetailRepository;
import com.vn.Gearvn.repository.OrderRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class OrderDetailService {

	@Autowired
	private OrderDetailRepository orderDetailRepository;

	@Autowired
	private OrderRepository orderRepository;

	public List<OrderDetails> findByUser(Users users) {
		return orderDetailRepository.findByOrders_Users(users);
	}

	public void deleteByOrder(Orders order) {
		orderDetailRepository.deleteAll(order.getOrderDetails());
	}

	public BigDecimal calculateTotalOrderDetails(List<OrderDetails> orderDetails) {
		return orderDetails.stream()
				.map(OrderDetails::getTotal)
				.reduce(BigDecimal.ZERO, BigDecimal::add);
	}

	public void update(Long id, String status) {
		OrderDetails orderDetail = orderDetailRepository.findById(id).get();
		orderDetail.setStatus(status);
		orderDetailRepository.save(orderDetail);
	}

	/**
	 * Doanh thu trong khoảng thời gian (1 ngày, 1 tháng, 1 năm tính đến hiện tại)
	 */
	public BigDecimal getRevenueByPeriod(ChronoUnit unit, long amount) {
		LocalDate startDate;

		if (unit == ChronoUnit.DAYS) {
			startDate = LocalDate.now().minusDays(amount);
		} else if (unit == ChronoUnit.MONTHS) {
			startDate = LocalDate.now().minusMonths(amount);
		} else if (unit == ChronoUnit.YEARS) {
			startDate = LocalDate.now().minusYears(amount);
		} else {
			throw new UnsupportedTemporalTypeException("Unsupported unit: " + unit);
		}

		Date sqlStartDate = java.sql.Date.valueOf(startDate);
		return orderDetailRepository.getRevenueByDate(sqlStartDate);
	}

	public List<Object[]> findTopSellingProducts() {
		return orderDetailRepository.findTopSellingProducts();
	}

	public OrderDetails getById(Long id) {
		return orderDetailRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Không tìm thấy OrderDetail với ID: " + id));
	}

	/**
	 * Doanh thu theo ngày cụ thể
	 */
	public List<Object[]> getRevenueByDate(LocalDate date) {
		return orderRepository.findRevenueByDate(date);
	}

	/**
	 * Doanh thu theo tháng của 1 năm cụ thể
	 */
	public BigDecimal getRevenueByMonth(int year, int month) {
		return orderDetailRepository.getRevenueByMonth(year, month);
	}

	/**
	 * Doanh thu theo năm cụ thể
	 */
	public BigDecimal getRevenueByYear(int year) {
		return orderDetailRepository.getRevenueByYear(year);
	}
}
