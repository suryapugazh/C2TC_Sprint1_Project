package com.tnsif.adminservice.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Admin {

    // Table Schema
    @Id
    @Column(name = "id", unique = true, nullable = false)
    private int id;

    @Column(name = "name",  nullable = false)
    private String name;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "role", nullable = false)
    private String role;

    @Column(name = "status", nullable = false)
    private boolean status;

    @Column(name = "createdAt", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "phone")
    private String phone;

    @Column(name = "assignedSection", nullable = false)
    private String assignedSection;

    
    // Constructors
    public Admin() {}

    public Admin(int id, String name, String email, String password, String role, boolean status,
			LocalDateTime createdAt, String phone, String assignedSection) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.role = role;
		this.status = status;
		this.createdAt = createdAt;
		this.phone = phone;
		this.assignedSection = assignedSection;
	}
    

	// Getter and Setters
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAssignedSection() {
		return assignedSection;
	}

	public void setAssignedSection(String assignedSection) {
		this.assignedSection = assignedSection;
	}

	
	@Override
	public String toString() {
		return "Admin [id=" + id + ", name=" + name + ", email=" + email + ", password=" + password + ", role=" + role
				+ ", status=" + status + ", createdAt=" + createdAt + ", phone=" + phone + ", assignedSection="
				+ assignedSection + "]";
	}
	
}
