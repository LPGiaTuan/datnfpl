package com.vn.Gearvn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vn.Gearvn.entity.Authorities;

@Repository
public interface AuthorityRepository extends JpaRepository<Authorities, Long> {
	Authorities findByRoles_Name(String string);
}
