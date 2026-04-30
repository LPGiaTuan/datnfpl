package com.vn.Gearvn.service;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vn.Gearvn.entity.Cart;
import com.vn.Gearvn.entity.OrderDetails;
import com.vn.Gearvn.entity.Orders;
import com.vn.Gearvn.entity.Users;
import com.vn.Gearvn.repository.CartRepository;
import com.vn.Gearvn.repository.OrderDetailRepository;
import com.vn.Gearvn.repository.OrderRepository;
import com.vn.Gearvn.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class OrderSerivce {
	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private CartRepository cartRepository;

	@Autowired
	private OrderDetailRepository orderDetailRepository;

	@Autowired
	private OrderDetailService orderDetailService;

	@Autowired
	private MailService mailService;

	public void save(Orders orders, String username) {
		Users users = userRepository.findByUsername(username);
		orders.setUsers(users);
		orders.setDate(new Date());

		List<Cart> carts = cartRepository.findByUsers(users);

        if (carts.isEmpty()) {
            throw new RuntimeException("Giỏ hàng trống, không thể đặt hàng!");
        }

		orderRepository.save(orders);

		List<OrderDetails> orderDetails = new ArrayList<>();
        for (Cart cart : carts) {
            OrderDetails orderDetail = new OrderDetails();
            orderDetail.setOrders(orders);
            orderDetail.setName(cart.getName());
            orderDetail.setTotal(cart.getTotal());
            orderDetail.setQuantity(cart.getQuantity());
            orderDetail.setPhoto(cart.getPhoto());
            orderDetail.setStatus("Đang xử lý");

            orderDetails.add(orderDetail);
        }

        orderDetailRepository.saveAll(orderDetails);
        cartRepository.deleteAll(carts);
		// Gửi email xác nhận đơn hàng
		StringBuilder content = new StringBuilder();
		content.append("<h3>Xin chào ").append(users.getUsername()).append(",</h3>");
		content.append("<p>Bạn đã đặt hàng thành công với các sản phẩm sau:</p>");
		content.append("<ul>");

		BigDecimal total = BigDecimal.ZERO;
		DecimalFormat formatter = new DecimalFormat("#,###");

		for (OrderDetails od : orderDetails) {
			content.append("<li>")
					.append(od.getName())
					.append(" - SL: ").append(od.getQuantity())
					.append(" - Tổng: ").append(formatter.format(od.getTotal()))
					.append(" VNĐ</li>");
			total = total.add(od.getTotal());
		}

		content.append("</ul>");
		content.append("<p><b>Tổng đơn hàng: ").append(formatter.format(total)).append(" VNĐ</b></p>");
		content.append("<p>Cảm ơn bạn đã mua sắm tại PhoneHub!</p>");

		mailService.sendOrderConfirmation(
				users.getEmail(),
				"Xác nhận đơn hàng từ PhoneHub",
				content.toString()
		);

	}

	public void deleteOrderById(Long orderId, Users user) {
        Orders order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng!"));

        orderDetailService.deleteByOrder(order);
        orderRepository.delete(order);
    }

	public List<Orders> findAll() {
		return orderRepository.findAll();
	}

	public List<Orders> findByUsers(Users users) {
		return orderRepository.findByUsers(users);
	}

	public Orders getById(Long id) {
		return orderRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng với ID: " + id));
	}
	public BigDecimal getTotalSpentByUser(Users user) {
		List<Orders> orders = orderRepository.findByUsers(user);  // Lấy tất cả đơn hàng của người dùng
		BigDecimal totalSpent = BigDecimal.ZERO;

		// Tính tổng chi tiêu từ các đơn hàng
		for (Orders order : orders) {
			totalSpent = totalSpent.add(order.getTotalAmount()); // Giả sử có phương thức getTotalAmount() trong Orders
		}

		return totalSpent;
	}

	public List<Cart> findCartsByUsername(String username) {
		Users users = userRepository.findByUsername(username);
		return cartRepository.findByUsers(users);
	}

}
