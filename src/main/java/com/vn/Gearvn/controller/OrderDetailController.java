package com.vn.Gearvn.controller;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.vn.Gearvn.entity.OrderDetails;
import com.vn.Gearvn.entity.Orders;
import com.vn.Gearvn.entity.Users;
import com.vn.Gearvn.service.OrderDetailService;
import com.vn.Gearvn.service.OrderSerivce;
import com.vn.Gearvn.service.UserService;

@Controller
@RequestMapping("/gearvn/order-detail")
public class OrderDetailController {
	@Autowired
	private OrderDetailService orderDetailService;
	
	@Autowired
	private OrderSerivce orderSerivce;
	
	@Autowired
	private UserService userService;
	
	@GetMapping("/")
	public String home(Model model) {
	    try {
	        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
	        String username = authentication.getName();
	        Users users = userService.findByUsername(username);

	        List<Orders> orders = orderSerivce.findByUsers(users);
	        model.addAttribute("orders", orders);

	        Map<Long, BigDecimal> totalPerOrder = new HashMap<>();

	        for (Orders order : orders) {
	            BigDecimal total = order.getOrderDetails().stream()
	                                    .map(OrderDetails::getTotal)
	                                    .reduce(BigDecimal.ZERO, BigDecimal::add);
	            totalPerOrder.put(order.getId(), total);
	        }

	        model.addAttribute("totalPerOrder", totalPerOrder);

	    } catch (Exception e) {
	        System.out.println(e.getMessage());
	    }

	    return "order/detail";
	}
	
	@PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        try {
        	Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            Users user = userService.findByUsername(username);

            orderSerivce.deleteOrderById(id, user);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

        return "redirect:/gearvn/order-detail/";
    }
}
