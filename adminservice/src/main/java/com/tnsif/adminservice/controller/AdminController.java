package com.tnsif.adminservice.controller;

import org.springframework.web.bind.annotation.RestController;

import com.tnsif.adminservice.entity.Admin;
import com.tnsif.adminservice.service.AdminService;

import jakarta.persistence.NoResultException;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
public class AdminController {
	
	@Autowired
	private AdminService service;
	
	// GET all admins
	@GetMapping("/adminservice")
	public List<Admin> getAll() {
		return service.getAllAdmins();
	}
	
	// GET admin by id
	@GetMapping("/adminservice/{id}")
	public ResponseEntity<Admin> getById(@PathVariable Integer id) {
		try {
			Admin admin = service.getAdminById(id);
			return new ResponseEntity<Admin>(admin, HttpStatus.OK);
		} catch (NoResultException e) {
			return new ResponseEntity<Admin>(HttpStatus.NOT_FOUND);
		}
	}
		
	// POST - create new admin
	@PostMapping("/adminservice")
	public void save(@RequestBody Admin admin) {
		service.createAdmin(admin);
	}
	
	// PUT - update admin by id
	@PutMapping("/adminservice/{id}")
	public ResponseEntity<Admin> updateAdmin(@PathVariable Integer id, @RequestBody Admin update_admin) {
		try {
			Admin admin = service.getAdminById(id);

			admin.setName(update_admin.getName());
			admin.setEmail(update_admin.getEmail());
			admin.setPassword(update_admin.getPassword());
			admin.setRole(update_admin.getRole());
			admin.setStatus(update_admin.isStatus());
			admin.setPhone(update_admin.getPhone());
			admin.setAssignedSection(update_admin.getAssignedSection());

			service.updateAdmin(admin);
			return new ResponseEntity<Admin>(admin, HttpStatus.OK);

		} catch (NoResultException e) {
			return new ResponseEntity<Admin>(HttpStatus.NOT_FOUND);
		}
	}
	
	// DELETE admin by id
	@DeleteMapping("/adminservice/{id}")
	public void delete(@PathVariable Integer id) {
		service.deleteAdmin(id);
	}
}
