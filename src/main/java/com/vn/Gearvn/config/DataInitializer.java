package com.vn.Gearvn.config;

import com.vn.Gearvn.entity.Authorities;
import com.vn.Gearvn.entity.Roles;
import com.vn.Gearvn.entity.Users;
import com.vn.Gearvn.repository.RoleRepository;
import com.vn.Gearvn.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Tạo role ADMIN nếu chưa có
        Roles adminRole = roleRepository.findByName("ROLE_ADMIN");
        if (adminRole == null) {
            adminRole = new Roles();
            adminRole.setName("ROLE_ADMIN");
            roleRepository.save(adminRole);
        }

        // Tạo tài khoản admin nếu chưa có
        if (userRepository.findByUsername("admin") == null) {
            Users admin = new Users();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123")); // Đổi mật khẩu nếu muốn
            admin.setEmail("admin@example.com");
            admin.setPhone("0123456789");

            Authorities authority = new Authorities();
            authority.setUsers(admin);
            authority.setRoles(adminRole);

            List<Authorities> authList = new ArrayList<>();
            authList.add(authority);
            admin.setAuthorities(authList);

            userRepository.save(admin);
            System.out.println("✔ Tài khoản admin đã được khởi tạo.");
        }
    }
}
