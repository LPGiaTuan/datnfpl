
package com.vn.Gearvn.service;

import com.vn.Gearvn.entity.OrderDetails;
import com.vn.Gearvn.entity.Orders;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class MailService {
    @Autowired
    private JavaMailSender mailSender;

    public void sendForgotPasswordEmail(String to, String token) {
        String subject = "Khôi phục mật khẩu";
        String content = "Nhấn vào liên kết dưới đây để đặt lại mật khẩu:\n"
                + "http://localhost:8080/gearvn/reset-password?token=" + token;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(content);

        mailSender.send(message);
    }

    public void sendOrderConfirmation(String toEmail, String subject, String content) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(toEmail);
            helper.setSubject(subject);
            helper.setText(content, true); // HTML

            mailSender.send(message);
            System.out.println("✔ Gửi mail xác nhận đơn hàng thành công đến " + toEmail);
        } catch (Exception e) {
            System.err.println("✖ Lỗi gửi mail: " + e.getMessage());
        }
    }

    public void sendDeliveryNotification(Orders order) {
        LocalDate estimatedDate = LocalDate.now().plusDays(3);
        DecimalFormat formatter = new DecimalFormat("#,###");

        StringBuilder content = new StringBuilder();
        content.append("<p>Xin chào ").append(order.getFullname()).append(",</p>");
        content.append("<p>Đơn hàng của bạn hiện đang trên đường giao.</p>");
        content.append("<p>Dự kiến sẽ đến tay bạn vào ngày <strong>")
                .append(estimatedDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))
                .append("</strong>.</p>");
        content.append("<p>Dưới đây là danh sách sản phẩm:</p>");
        content.append("<ul>");

        BigDecimal total = BigDecimal.ZERO;

        for (OrderDetails od : order.getOrderDetails()) {
            content.append("<li>")
                    .append(od.getName())
                    .append(" - SL: ").append(od.getQuantity())
                    .append(" - Tổng: ").append(formatter.format(od.getTotal()))
                    .append(" VNĐ</li>");
            total = total.add(od.getTotal());
        }

        content.append("</ul>");
        content.append("<p><b>Tổng đơn hàng: ").append(formatter.format(total)).append(" VNĐ</b></p>");
        content.append("<p>📱 <b>Lưu ý: Bạn nhớ cầm điện thoại nhé!</b></p>");
        content.append("<br><p>Trân trọng,<br>Gearvn</p>");

        sendOrderConfirmation(order.getEmail(), "Thông báo: Đơn hàng đang trên đường giao", content.toString());

    }
    public void sendDeliverySuccess(Orders order) {
        DecimalFormat formatter = new DecimalFormat("#,###");

        StringBuilder content = new StringBuilder();
        content.append("<p>🎉 Xin chúc mừng ").append(order.getFullname()).append(",</p>");
        content.append("<p>Đơn hàng của bạn đã được <strong>giao thành công</strong>.</p>");
        content.append("<p>Thông tin đơn hàng:</p>");
        content.append("<ul>");

        BigDecimal total = BigDecimal.ZERO;

        for (OrderDetails od : order.getOrderDetails()) {
            content.append("<li>")
                    .append(od.getName())
                    .append(" - SL: ").append(od.getQuantity())
                    .append(" - Tổng: ").append(formatter.format(od.getTotal()))
                    .append(" VNĐ</li>");
            total = total.add(od.getTotal());
        }

        content.append("</ul>");
        content.append("<p><b>Tổng đơn hàng: ").append(formatter.format(total)).append(" VNĐ</b></p>");
        content.append("<p>Cảm ơn bạn đã mua sắm tại Gearvn! 💖</p>");
        content.append("<br><p>Trân trọng,<br>Đội ngũ Gearvn</p>");

        sendOrderConfirmation(order.getEmail(), "✅ Đơn hàng của bạn đã được giao thành công", content.toString());
    }


}
