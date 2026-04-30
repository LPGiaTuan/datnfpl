package com.vn.Gearvn.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/gearvn/sign-in")
public class SignInController {
	@GetMapping({"","/"})
	public String home() {	
		return "security/sign-in/index";
	}
	
	@GetMapping("/success")
	public String success(RedirectAttributes redirectAttributes) {
		redirectAttributes.addFlashAttribute("success", "Đăng Nhập Thành Công!");

		return "redirect:/gearvn/products/";
	}
	
	@GetMapping("/fail")
	public String fail(RedirectAttributes redirectAttributes) {
		redirectAttributes.addFlashAttribute("fail", "Sai Tài Khoản Hoặc Mật Khẩu!");
		
		return "redirect:/gearvn/sign-in/";
	}
	
	@GetMapping("/unauthoried")
	public String unauthoried(RedirectAttributes redirectAttributes) {
		redirectAttributes.addFlashAttribute("fail", "Bạn không có quyền sử dụng chức năng này!");
		
		return "redirect:/gearvn/sign-in/";
	}
}
