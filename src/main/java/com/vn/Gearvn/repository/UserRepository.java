	package com.vn.Gearvn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vn.Gearvn.entity.Users;

@Repository
public interface UserRepository extends JpaRepository<Users, String> {
	Users findByUsername(String username);
	void deleteByUsername(String username);
}
