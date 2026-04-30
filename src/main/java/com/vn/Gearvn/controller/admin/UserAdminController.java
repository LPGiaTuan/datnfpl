package com.vn.Gearvn.controller.admin;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.vn.Gearvn.entity.Users;
import com.vn.Gearvn.service.UserService;

@Controller
@RequestMapping("/gearvn/admin/users")
public class UserAdminController {
	@Autowired
	private UserService userService;

	@GetMapping("/")
	public String home(Model model) {
		try {
			List<Users> users = userService.findAll();
			model.addAttribute("users", users);

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		return "users/admin";
	}

	@GetMapping("/delete/{username}")
	public String delete(@PathVariable("username") String username, Model model) {
		try {
			userService.deleteByUsername(username);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		return "redirect:/gearvn/admin/users/";
	}

	// Phương thức xem chi tiết người dùng
	@GetMapping("/detail/{username}")
	public String viewUserDetail(@PathVariable("username") String username, Model model) {
		try {
			Users user = userService.getUserDetails(username);  // Lấy chi tiết người dùng
			model.addAttribute("user", user);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return "users/detail";  // Trả về trang detail.html
	}

	// Phương thức khóa người dùng
	@GetMapping("/lock/{username}")
	public String lockUser(@PathVariable("username") String username) {
		try {
			userService.lockUser(username);  // Gọi phương thức khóa người dùng
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return "redirect:/gearvn/admin/users/";  // Quay lại trang danh sách người dùng
	}

	// Phương thức mở khóa người dùng
	@GetMapping("/unlock/{username}")
	public String unlockUser(@PathVariable("username") String username) {
		try {
			userService.unlockUser(username);  // Gọi phương thức mở khóa người dùng
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return "redirect:/gearvn/admin/users/";  // Quay lại trang danh sách người dùng
	}

}
