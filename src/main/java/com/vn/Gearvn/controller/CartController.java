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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.vn.Gearvn.entity.Cart;
import com.vn.Gearvn.entity.Products;
import com.vn.Gearvn.entity.Users;
import com.vn.Gearvn.service.CartService;
import com.vn.Gearvn.service.ProductService;
import com.vn.Gearvn.service.UserService;

@Controller
@RequestMapping("/gearvn/cart")
public class CartController {
	@Autowired
	private CartService cartService;

	@Autowired
	private UserService userService;

	@Autowired
	private ProductService productService;

	@GetMapping("/")
	public String home(Model model) {
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			String username = authentication.getName();

			Users users = userService.findByUsername(username);

			List<Cart> carts = cartService.findAllByUsername(users);
			model.addAttribute("carts", carts);

			BigDecimal total = carts.stream()
					.map(cart -> cart.getPrice().multiply(BigDecimal.valueOf(cart.getQuantity())))
					.reduce(BigDecimal.ZERO, BigDecimal::add);
			model.addAttribute("total", total);

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		return "cart/index";
	}

	@PostMapping("/save/{id}")
	public String save(@PathVariable("id") Long id, Model model) {
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			String username = authentication.getName();

			Users users = userService.findByUsername(username);
			Products products = productService.findById(id);

			// Kiểm tra số lượng sản phẩm
			if (products.getQuantity() == 0) {
				model.addAttribute("error", "Sản phẩm này đã hết hàng!");
				return "product/index";
			}

			Cart cart = cartService.findAllByUserAndProduct(users, products);

			if (cart != null) {
				cart.setQuantity(cart.getQuantity() + 1);
				cart.setTotal(cart.getPrice().multiply(BigDecimal.valueOf(cart.getQuantity())));
			} else {
				cart = new Cart();
				cart.setUsers(users);
				cart.setProducts(products);
				cart.setName(products.getName());
				cart.setPrice(products.getPrice());
				cart.setQuantity(1);
				cart.setTotal(products.getPrice());
				cart.setPhoto(products.getPhoto());
			}

			cartService.save(cart);

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		return "redirect:/gearvn/cart/";
	}

	@GetMapping("/delete/{id}")
	public String delete(@PathVariable("id") Long id, Model model) {
		try {
			cartService.deleteById(id);

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		return "redirect:/gearvn/cart/";
	}

	@PostMapping("/update/{id}/{quantity}")
	@ResponseBody
	public Map<String, Object> updateQuantity(@PathVariable("id") Long id, @PathVariable("quantity") int quantity) {
		Map<String, Object> response = new HashMap<>();

		try {
			Cart cart = cartService.findById(id);
			if (cart != null) {
				// Kiểm tra số lượng tồn kho
				if (cart.getProducts().getQuantity() < quantity) {
					response.put("success", false);
					response.put("message", "Số lượng yêu cầu vượt quá số lượng còn lại của sản phẩm!");
				} else {
					cart.setQuantity(quantity);
					cart.setTotal(cart.getPrice().multiply(BigDecimal.valueOf(quantity)));
					cartService.save(cart);

					List<Cart> carts = cartService.findAllByUsername(cart.getUsers());
					BigDecimal cartTotal = carts.stream()
							.map(Cart::getTotal)
							.reduce(BigDecimal.ZERO, BigDecimal::add);

					int totalQuantity = carts.stream().mapToInt(Cart::getQuantity).sum();

					response.put("success", true);
					response.put("newTotal", cart.getTotal());
					response.put("cartTotal", cartTotal);
					response.put("totalQuantity", totalQuantity);
				}
			} else {
				response.put("success", false);
				response.put("message", "Không tìm thấy sản phẩm trong giỏ hàng.");
			}
		} catch (Exception e) {
			response.put("success", false);
			response.put("error", e.getMessage());
		}

		return response;
	}

	//	// Đặt hàng và chuyển qua trang lịch sử mua hàng
//	@PostMapping("/place-order/{id}")
//	public String placeOrder(@PathVariable("id") Long id, Model model) {
//		try {
//			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//			String username = authentication.getName();
//
//			Users users = userService.findByUsername(username);
//			Products product = productService.findById(id);
//
//			// Kiểm tra sản phẩm có còn hàng không
//			if (product.getQuantity() == 0) {
//				model.addAttribute("error", "Sản phẩm đã hết hàng.");
//				return "redirect:/gearvn/cart/";
//			}
//
//			// Tiến hành tạo đơn hàng từ giỏ hàng
//			// (Bạn có thể tạo một đơn hàng mới ở đây, ví dụ là gọi phương thức từ service để lưu vào cơ sở dữ liệu)
//
//			// Sau khi đặt hàng, chuyển hướng tới lịch sử mua hàng
//			return "redirect:/gearvn/orders/";
//
//		} catch (Exception e) {
//			model.addAttribute("error", "Đặt hàng không thành công.");
//			return "redirect:/gearvn/cart/";
//		}
//	}
	@PostMapping("/ajax/save/{id}")
	@ResponseBody
	public Map<String, Object> ajaxSave(@PathVariable("id") Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			String username = authentication.getName();

			Users users = userService.findByUsername(username);
			Products products = productService.findById(id);

			if (products.getQuantity() == 0) {
				response.put("success", false);
				response.put("message", "Sản phẩm này đã hết hàng!");
				return response;
			}

			Cart cart = cartService.findAllByUserAndProduct(users, products);

			if (cart != null) {
				cart.setQuantity(cart.getQuantity() + 1);
				cart.setTotal(cart.getPrice().multiply(BigDecimal.valueOf(cart.getQuantity())));
			} else {
				cart = new Cart();
				cart.setUsers(users);
				cart.setProducts(products);
				cart.setName(products.getName());
				cart.setPrice(products.getPrice());
				cart.setQuantity(1);
				cart.setTotal(products.getPrice());
				cart.setPhoto(products.getPhoto());
			}

			cartService.save(cart);

			// Tính tổng số lượng sản phẩm trong giỏ
			List<Cart> carts = cartService.findAllByUsername(users);
			int totalQuantity = carts.stream().mapToInt(Cart::getQuantity).sum();

			response.put("success", true);
			response.put("message", "Đã thêm vào giỏ hàng");
			response.put("totalQuantity", totalQuantity); // Trả về tổng số lượng giỏ hàng

		} catch (Exception e) {
			response.put("success", false);
			response.put("error", e.getMessage());
		}

		return response;
	}

	@GetMapping("/count")
	@ResponseBody
	public Map<String, Object> getCartCount() {
		Map<String, Object> response = new HashMap<>();
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
			String username = authentication.getName();

			// Nếu chưa đăng nhập thì trả về 0
			if (username == null || username.equals("anonymousUser")) {
				response.put("totalQuantity", 0);
				return response;
			}

			Users users = userService.findByUsername(username);
			List<Cart> carts = cartService.findAllByUsername(users);
			int totalQuantity = carts.stream().mapToInt(Cart::getQuantity).sum();

			response.put("totalQuantity", totalQuantity);
		} catch (Exception e) {
			response.put("totalQuantity", 0);
		}

		return response;
	}

}
