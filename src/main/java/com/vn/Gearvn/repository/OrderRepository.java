package com.vn.Gearvn.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.vn.Gearvn.entity.Orders;
import com.vn.Gearvn.entity.Users;

@Repository
public interface OrderRepository extends JpaRepository<Orders, Long> {
	List<Orders> findByUsers(Users users);

	@Query("SELECT o.date, SUM(od.total) " +
			"FROM Orders o JOIN o.orderDetails od " +
			"WHERE o.date = :date " +
			"GROUP BY o.date")
	List<Object[]> findRevenueByDate(@Param("date") LocalDate date);
}
