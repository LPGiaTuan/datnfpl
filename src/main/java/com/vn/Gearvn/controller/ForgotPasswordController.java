package com.vn.Gearvn.controller;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.vn.Gearvn.entity.Users;
import com.vn.Gearvn.service.MailService;
import com.vn.Gearvn.service.UserService;

@Controller
@RequestMapping("/gearvn")
public class ForgotPasswordController {

    @Autowired
    private UserService userService;

    @Autowired
    private MailService mailService;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // Lưu token tạm thời (ở bước sau sẽ thay bằng DB)
    public static ConcurrentHashMap<String, String> tokenStore = new ConcurrentHashMap<>();

    @GetMapping("/forgot-password")
    public String showForgotPasswordForm() {
        return "security/forgot-password/forgot-password";
    }

    @PostMapping("/forgot-password")
    public String processForgotPassword(
            @RequestParam("email") String email,
            RedirectAttributes redirectAttributes) {
        try {
            // Tìm user theo email
            Users user = userService.findAll()
                    .stream()
                    .filter(u -> u.getEmail().equalsIgnoreCase(email))
                    .findFirst()
                    .orElse(null);

            if (user == null) {
                redirectAttributes.addFlashAttribute("error", "Email không tồn tại trong hệ thống!");
                return "redirect:/gearvn/forgot-password";
            }

            // Tạo token ngẫu nhiên
            String token = UUID.randomUUID().toString();
            tokenStore.put(token, user.getUsername());

            // Gửi mail
            mailService.sendForgotPasswordEmail(email, token);

            redirectAttributes.addFlashAttribute("success", "Đã gửi email đặt lại mật khẩu!");
        } catch (Exception e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("error", "Có lỗi xảy ra khi gửi email!");
        }

        return "redirect:/gearvn/forgot-password";
    }
    @GetMapping("/reset-password")
    public String showResetPasswordForm(@RequestParam("token") String token, RedirectAttributes redirectAttributes, org.springframework.ui.Model model) {
        String username = tokenStore.get(token);
        if (username == null) {
            redirectAttributes.addFlashAttribute("error", "Token không hợp lệ hoặc đã hết hạn!");
            return "redirect:/gearvn/forgot-password";
        }

        model.addAttribute("token", token);
        return "security/reset-password/reset-password";
    }

    @PostMapping("/reset-password")
    public String processResetPassword(@RequestParam("token") String token,
                                       @RequestParam("password") String password,
                                       RedirectAttributes redirectAttributes) {
        String username = tokenStore.get(token);
        if (username == null) {
            redirectAttributes.addFlashAttribute("error", "Token không hợp lệ hoặc đã hết hạn!");
            return "redirect:/gearvn/forgot-password";
        }

        Users user = userService.findByUsername(username);
        if (user == null) {
            redirectAttributes.addFlashAttribute("error", "Người dùng không tồn tại!");
            return "redirect:/gearvn/forgot-password";
        }

        // Cập nhật mật khẩu mới
        user.setPassword(passwordEncoder.encode(password));
        userService.updatePassword(user.getUsername(), password); // hoặc tạo hàm updatePassword()

        // Xoá token
        tokenStore.remove(token);

        redirectAttributes.addFlashAttribute("success", "Đặt lại mật khẩu thành công. Vui lòng đăng nhập lại.");
        return "redirect:/gearvn/sign-in/";
    }
}

