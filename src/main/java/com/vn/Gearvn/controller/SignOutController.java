package com.vn.Gearvn.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/gearvn/sign-out")
public class SignOutController {
	@GetMapping("/")
	public String home() {
		return "redirect:/gearvn/sign-in/";
	}
	
	@GetMapping("/success")
	public String success(RedirectAttributes redirectAttributes) {
		redirectAttributes.addFlashAttribute("success", "Đăng xuất thành công!");
	    return "redirect:/gearvn/sign-in/";
	}
}
