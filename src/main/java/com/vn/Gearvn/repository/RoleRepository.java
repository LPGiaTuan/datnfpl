package com.vn.Gearvn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vn.Gearvn.entity.Roles;

@Repository
public interface RoleRepository extends JpaRepository<Roles, String> {
	Roles findByName(String string);
}
