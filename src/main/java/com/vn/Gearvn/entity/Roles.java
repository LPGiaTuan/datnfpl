package com.vn.Gearvn.entity;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "roles")
public class Roles {
	@Id
	private String name;
	
	@OneToMany(mappedBy = "roles")
	private List<Authorities> authorities;

	public void setName(String name) {
		this.name = name;
	}

	public void setAuthorities(List<Authorities> authorities) {
		this.authorities = authorities;
	}

	public String getName() {
		return name;
	}

	public List<Authorities> getAuthorities() {
		return authorities;
	}
}
