package com.vn.Gearvn.controller.admin;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.vn.Gearvn.service.OrderDetailService;

@Controller
@RequestMapping("/gearvn/admin/statistics")
public class StatisticsController {

    @Autowired
    private OrderDetailService orderDetailService;

    @GetMapping("/day")
    public String getRevenueByDay(@RequestParam("date") String dateStr, Model model) {
        LocalDate date = LocalDate.parse(dateStr);
        List<Object[]> dailyRevenue = orderDetailService.getRevenueByDate(date);
        model.addAttribute("dailyRevenue", dailyRevenue);
        model.addAttribute("selectedDate", dateStr);

        // ✅ Thêm doanh thu theo tháng và năm của ngày được chọn
        BigDecimal revenueMonthFromDay = orderDetailService.getRevenueByMonth(date.getYear(), date.getMonthValue());
        BigDecimal revenueYearFromDay = orderDetailService.getRevenueByYear(date.getYear());
        model.addAttribute("revenueMonthFromDay", revenueMonthFromDay);
        model.addAttribute("revenueYearFromDay", revenueYearFromDay);

        // ✅ Gọi dữ liệu giống trang home (hôm nay, tháng này, năm nay)
        model.addAttribute("revenueToday", orderDetailService.getRevenueByPeriod(ChronoUnit.DAYS, 1));
        model.addAttribute("revenueThisMonth", orderDetailService.getRevenueByPeriod(ChronoUnit.MONTHS, 1));
        model.addAttribute("revenueThisYear", orderDetailService.getRevenueByPeriod(ChronoUnit.YEARS, 1));
        model.addAttribute("topProducts", orderDetailService.findTopSellingProducts());

        return "statistics/index";
    }

    @GetMapping("/")
    public String home(Model model) {
        BigDecimal revenueToday = orderDetailService.getRevenueByPeriod(ChronoUnit.DAYS, 1);
        BigDecimal revenueThisMonth = orderDetailService.getRevenueByPeriod(ChronoUnit.MONTHS, 1);
        BigDecimal revenueThisYear = orderDetailService.getRevenueByPeriod(ChronoUnit.YEARS, 1);
        List<Object[]> topProducts = orderDetailService.findTopSellingProducts();

        model.addAttribute("revenueToday", revenueToday);
        model.addAttribute("revenueThisMonth", revenueThisMonth);
        model.addAttribute("revenueThisYear", revenueThisYear);
        model.addAttribute("topProducts", topProducts);

        return "statistics/index";
    }
}
