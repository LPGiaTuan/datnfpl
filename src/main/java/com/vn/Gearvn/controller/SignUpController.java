package com.vn.Gearvn.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.vn.Gearvn.service.UserService;

@Controller
@RequestMapping("/gearvn/sign-up")
public class SignUpController {
	@Autowired
	private UserService userService;

	@GetMapping("/")
	public String home() {
		return "security/sign-up/index";
	}

	@PostMapping("/save")
	public String save(
			@RequestParam("username") String username,
	        @RequestParam("password") String password,
	        @RequestParam("email") String email,
	        @RequestParam("phone") String phone,
			@RequestParam("address") String address,
	        RedirectAttributes redirectAttributes) {
		try {
			userService.signUp(username, password, phone, email);

			redirectAttributes.addFlashAttribute("success", "Đăng ký thành công");
			return "redirect:/gearvn/sign-up/";
		} catch (Exception e) {
			System.out.println(e.getMessage());
			redirectAttributes.addFlashAttribute("fail", "Đăng ký thất bại");
			return "redirect:/gearvn/sign-up/";
		}
	}
}
