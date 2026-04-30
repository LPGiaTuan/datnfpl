package com.vn.Gearvn.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.vn.Gearvn.entity.Authorities;
import com.vn.Gearvn.entity.Roles;
import com.vn.Gearvn.entity.Users;
import com.vn.Gearvn.repository.RoleRepository;
import com.vn.Gearvn.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class UserService {
	@Autowired
	private UserRepository userRepository;

	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Autowired
	private OrderSerivce orderService;  // Inject OrderService vào UserService

	public Users findByUsername(String username) {
		return userRepository.findByUsername(username);
	}

	public Users signUp(String username, String password, String phone, String email) {
		if (userRepository.findByUsername(username) != null) {
			throw new RuntimeException("Username đã tồn tại!");
		}

		Users users = new Users();
		users.setUsername(username);
		users.setPassword(passwordEncoder.encode(password));
		users.setEmail(email);
		users.setPhone(phone);

		Roles roles = roleRepository.findByName("ROLE_CLIENT");

		Authorities authorities = new Authorities();
		authorities.setUsers(users);
		authorities.setRoles(roles);

		List<Authorities> authoritiesList = new ArrayList<>();
		authoritiesList.add(authorities);
		users.setAuthorities(authoritiesList);

		return userRepository.save(users);
	}

	public void updatePassword(String username, String newPassword) {
		Users user = userRepository.findByUsername(username);
		if (user == null) {
			throw new RuntimeException("Người dùng không tồn tại!");
		}
		user.setPassword(passwordEncoder.encode(newPassword));
		userRepository.save(user);
	}

	public List<Users> findAll() {
		return userRepository.findAll();
	}

	public void deleteByUsername(String username) {
		userRepository.deleteByUsername(username);
	}

	// Lấy chi tiết người dùng và tính tổng chi tiêu
	public Users getUserDetails(String username) {
		Users user = userRepository.findByUsername(username);
		if (user == null) {
			throw new RuntimeException("User not found");
		}

		// Lấy tổng chi tiêu từ OrderService
		BigDecimal totalSpent = getTotalSpentByUser(user);
		user.setTotalSpent(totalSpent);  // Lưu tổng chi tiêu vào user
		return user;
	}

	// Phương thức tính tổng chi tiêu của người dùng từ các đơn hàng
	public BigDecimal getTotalSpentByUser(Users user) {
		return orderService.getTotalSpentByUser(user);  // Gọi phương thức từ OrderService
	}
	// Phương thức khóa người dùng
	public void lockUser(String username) {
		Users user = userRepository.findByUsername(username);
		if (user == null) {
			throw new RuntimeException("User not found");
		}

		// Kiểm tra vai trò người dùng (không khóa admin)
		boolean isAdmin = user.getAuthorities().stream()
				.anyMatch(authority -> authority.getRoles().getName().equals("ROLE_ADMIN"));

		if (isAdmin) {
			throw new RuntimeException("Cannot lock an admin user");
		}

		// Khóa người dùng
		user.setActive(false);
		userRepository.save(user);
	}

	// Phương thức mở khóa người dùng
	public void unlockUser(String username) {
		Users user = userRepository.findByUsername(username);
		if (user == null) {
			throw new RuntimeException("User not found");
		}

		// Kiểm tra vai trò người dùng (không mở khóa admin)
		boolean isAdmin = user.getAuthorities().stream()
				.anyMatch(authority -> authority.getRoles().getName().equals("ROLE_ADMIN"));

		if (isAdmin) {
			throw new RuntimeException("Cannot unlock an admin user");
		}

		// Mở khóa người dùng
		user.setActive(true);
		userRepository.save(user);
	}
}
