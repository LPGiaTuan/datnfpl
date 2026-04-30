package com.vn.Gearvn.controller.admin;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.vn.Gearvn.service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.vn.Gearvn.entity.OrderDetails;
import com.vn.Gearvn.entity.Orders;
import com.vn.Gearvn.service.OrderDetailService;
import com.vn.Gearvn.service.OrderSerivce;

@Controller
@RequestMapping("/gearvn/admin/orders")
public class OrderAdminController {
	@Autowired
	private OrderDetailService orderDetailService;

	@Autowired
	private OrderSerivce orderSerivce;
    @Autowired
    private MailService mailService;

	@GetMapping("/")
	public String home(Model model) {
		try {
			List<Orders> orders = orderSerivce.findAll();

			orders.sort(Comparator.comparing((Orders order) -> {
				String status = order.getOrderDetails().get(0).getStatus();
				if ("Đang xử lý".equals(status)) return 0;
				if ("Đang giao hàng".equals(status)) return 1;
				return 2;
			}).thenComparing(Orders::getDate, Comparator.reverseOrder()));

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

		return "order/admin";
	}

	@GetMapping("/update/{id}")
	public String update(@PathVariable("id") Long id,
						 @RequestParam("status") String status,
						 Model model,
						 RedirectAttributes redirectAttributes) {
		try {
			System.out.println("📦 Cập nhật trạng thái đơn hàng chi tiết ID: " + id);
			orderDetailService.update(id, status);

			if ("Đang giao hàng".equalsIgnoreCase(status.trim())) {
				OrderDetails detail = orderDetailService.getById(id); // cần có hàm này
				Orders order = detail.getOrders(); // lấy ngược lên Orders

				System.out.println("📧 Gửi mail giao hàng đến: " + order.getEmail());
				mailService.sendDeliveryNotification(order);
			}

			redirectAttributes.addFlashAttribute("successMessage", "Cập nhật trạng thái thành công!");

		} catch (Exception e) {
			redirectAttributes.addFlashAttribute("errorMessage", "Lỗi khi cập nhật trạng thái!");
			e.printStackTrace();
		}
		return "redirect:/gearvn/admin/orders/";
	}


}
