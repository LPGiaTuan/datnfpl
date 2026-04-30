package com.vn.Gearvn.repository;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.vn.Gearvn.entity.OrderDetails;
import com.vn.Gearvn.entity.Users;

@Repository
public interface OrderDetailRepository extends JpaRepository<OrderDetails, Long> {

	List<OrderDetails> findByOrders_Users(Users users);

	// ✅ Doanh thu từ một ngày trở đi (sử dụng cho thống kê hôm nay/tháng/năm)
	@Query("SELECT COALESCE(SUM(o.total), 0) FROM OrderDetails o WHERE o.orders.date >= :startDate")
	BigDecimal getRevenueByDate(@Param("startDate") Date startDate);

	// ✅ Top 5 sản phẩm bán chạy nhất
	@Query("SELECT o.name, SUM(o.quantity) as totalQuantity, SUM(o.total) as totalRevenue " +
			"FROM OrderDetails o GROUP BY o.name ORDER BY totalQuantity DESC")
	List<Object[]> findTopSellingProducts();

	// ✅ Tổng doanh thu của 1 tháng bất kỳ trong 1 năm
	@Query("SELECT COALESCE(SUM(od.total), 0) FROM Orders o JOIN o.orderDetails od " +
			"WHERE FUNCTION('YEAR', o.date) = :year AND FUNCTION('MONTH', o.date) = :month")
	BigDecimal getRevenueByMonth(@Param("year") int year, @Param("month") int month);

	// ✅ Tổng doanh thu của cả năm
	@Query("SELECT COALESCE(SUM(od.total), 0) FROM Orders o JOIN o.orderDetails od " +
			"WHERE FUNCTION('YEAR', o.date) = :year")
	BigDecimal getRevenueByYear(@Param("year") int year);
}
