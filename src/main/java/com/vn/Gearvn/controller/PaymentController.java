package com.vn.Gearvn.controller;

import com.vn.Gearvn.util.VNPayUtil;
import com.vn.Gearvn.service.OrderSerivce;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Controller
public class PaymentController {

    @Value("${vnpay.tmnCode}")
    private String vnp_TmnCode;

    @Value("${vnpay.hashSecret}")
    private String vnp_HashSecret;

    @Value("${vnpay.payUrl}")
    private String vnp_Url;

    @Value("${vnpay.returnUrl}")
    private String vnp_Returnurl;

    @org.springframework.beans.factory.annotation.Autowired
    private OrderSerivce orderSerivce;

    @PostMapping("/gearvn/orders/vnpay")
    public String vnpayPayment(HttpServletRequest request, Model model) throws Exception {
        // Lưu đơn hàng vào DB giống COD
        com.vn.Gearvn.entity.Orders orders = new com.vn.Gearvn.entity.Orders();
        orders.setFullname(request.getParameter("fullname"));
        orders.setPhone(request.getParameter("phone"));
        orders.setAddress(request.getParameter("address"));
        orders.setEmail(request.getParameter("email"));
        orders.setMethod("VNPAY");
        try {
            org.springframework.security.core.Authentication authentication = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
            String username = authentication.getName();
            orderSerivce.save(orders, username);
        } catch (Exception e) {
            e.printStackTrace();
        }

        String orderType = "other";
        String amountStr = request.getParameter("amount");
        java.math.BigDecimal amountBig = new java.math.BigDecimal(amountStr);
        long amount = amountBig.multiply(java.math.BigDecimal.valueOf(100)).longValue(); // Số tiền * 100 (VND)
        String bankCode = request.getParameter("bankCode");

        String vnp_TxnRef = String.valueOf(System.currentTimeMillis());
        String vnp_IpAddr = "127.0.0.1";
        String vnp_OrderInfo = "Thanh toan don hang: " + vnp_TxnRef;

        Map<String, String> vnp_Params = new HashMap<>();
        vnp_Params.put("vnp_Version", "2.1.0");
        vnp_Params.put("vnp_Command", "pay");
        vnp_Params.put("vnp_TmnCode", vnp_TmnCode);
        vnp_Params.put("vnp_Amount", String.valueOf(amount));
        vnp_Params.put("vnp_CurrCode", "VND");
        vnp_Params.put("vnp_TxnRef", vnp_TxnRef);
        vnp_Params.put("vnp_OrderInfo", vnp_OrderInfo);
        vnp_Params.put("vnp_OrderType", orderType);
        vnp_Params.put("vnp_Locale", "vn");
        vnp_Params.put("vnp_ReturnUrl", vnp_Returnurl);
        vnp_Params.put("vnp_IpAddr", vnp_IpAddr);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        String vnp_CreateDate = LocalDateTime.now().format(formatter);
        vnp_Params.put("vnp_CreateDate", vnp_CreateDate);
        if (bankCode != null && !bankCode.isEmpty()) {
            vnp_Params.put("vnp_BankCode", bankCode);
        }

        // Sắp xếp tham số theo thứ tự A-Z và build query string KHÔNG có vnp_SecureHash
        List<String> fieldNames = new ArrayList<>(vnp_Params.keySet());
        Collections.sort(fieldNames);
        StringBuilder hashData = new StringBuilder();
        StringBuilder query = new StringBuilder();
        for (String fieldName : fieldNames) {
            String fieldValue = vnp_Params.get(fieldName);
            if ((fieldValue != null) && (fieldValue.length() > 0)) {
                // ENCODE GIÁ TRỊ KHI HASH (giống Node.js)
                hashData.append(fieldName).append('=');
                hashData.append(java.net.URLEncoder.encode(fieldValue, java.nio.charset.StandardCharsets.US_ASCII.toString()));
                hashData.append('&');
                // Build query
                query.append(java.net.URLEncoder.encode(fieldName, java.nio.charset.StandardCharsets.US_ASCII.toString()));
                query.append('=');
                query.append(java.net.URLEncoder.encode(fieldValue, java.nio.charset.StandardCharsets.US_ASCII.toString()));
                query.append('&');
            }
        }
        // Xóa ký tự & cuối cùng
        hashData.deleteCharAt(hashData.length() - 1);
        query.deleteCharAt(query.length() - 1);

        // Log các bước để debug
        System.out.println("==== VNPAY DEBUG LOG ====");
        System.out.println("Params (sorted): " + fieldNames);
        for (String fieldName : fieldNames) {
            System.out.println(fieldName + " = " + vnp_Params.get(fieldName));
        }
        System.out.println("HashData: " + hashData.toString());
        System.out.println("Query (chưa có hash): " + query.toString());

        // Tạo secure hash
        String vnp_SecureHash = com.vn.Gearvn.util.VNPayUtil.hmacSHA512(vnp_HashSecret, hashData.toString());
        System.out.println("vnp_SecureHash: " + vnp_SecureHash);
        // Thêm secure hash vào cuối query string
        query.append("&vnp_SecureHash=").append(vnp_SecureHash);

        String paymentUrl = vnp_Url + "?" + query.toString();
        System.out.println("Final paymentUrl: " + paymentUrl);
        System.out.println("==== END VNPAY DEBUG LOG ====");

        return "redirect:" + paymentUrl;
    }

    @GetMapping("/vnpay-payment-return")
    public String vnpayReturn(HttpServletRequest request, Model model) {
        // Xử lý kết quả thanh toán ở đây
        model.addAttribute("vnp_ResponseCode", request.getParameter("vnp_ResponseCode"));
        model.addAttribute("vnp_TransactionNo", request.getParameter("vnp_TransactionNo"));
        model.addAttribute("vnp_Amount", request.getParameter("vnp_Amount"));
        return "order/vnpay_return";
    }
} 