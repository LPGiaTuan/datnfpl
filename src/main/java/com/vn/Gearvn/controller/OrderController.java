package com.vn.Gearvn.controller;

import com.vn.Gearvn.entity.Orders;
import com.vn.Gearvn.entity.Users;
import com.vn.Gearvn.service.OrderSerivce;
import com.vn.Gearvn.service.UserService; // dùng đúng service bạn đã có

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/gearvn/orders")
public class OrderController {

	@Autowired
	private OrderSerivce orderSerivce;

	@Autowired
	private UserService userService; // đổi tên thành đúng service bạn dùng

	@GetMapping("/")
	public String home(Model model) {
		Orders order = new Orders();
		BigDecimal total = BigDecimal.ZERO;

		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			String username = authentication.getName();

			// Lấy user từ UserService
			Users user = userService.findByUsername(username);

			// Tự động đổ thông tin người dùng vào đơn hàng
			order.setFullname(user.getUsername());
			order.setEmail(user.getEmail());
			order.setPhone(user.getPhone());
			order.setAddress(user.getAddress());
			order.setUsers(user);

			// Tính tổng tiền giỏ hàng
			List<com.vn.Gearvn.entity.Cart> carts = orderSerivce.findCartsByUsername(username);
			total = carts.stream()
					.map(cart -> cart.getPrice().multiply(BigDecimal.valueOf(cart.getQuantity())))
					.reduce(BigDecimal.ZERO, BigDecimal::add);
		} catch (Exception e) {
			e.printStackTrace();
		}

		model.addAttribute("order", order);
		model.addAttribute("total", total);
		return "order/index";
	}

	@PostMapping("/save")
	public String save(@ModelAttribute Orders orders) {
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			String username = authentication.getName();

			// Gán lại người dùng trước khi lưu
			Users user = userService.findByUsername(username);
			orders.setUsers(user);

			orderSerivce.save(orders, username);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return "redirect:/gearvn/order-detail/";
	}
}
