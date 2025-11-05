package com.tnsif.adminservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.adminservice.entity.Admin;
import com.tnsif.adminservice.repository.AdminRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    // Get all admins
    public List<Admin> getAllAdmins() {
            return adminRepository.findAll();
    }

    // Get admin by id
    public Admin getAdminById(int id) {
    	return adminRepository.findById(id).get();
        
    }

    // Create admin
    public Admin createAdmin(Admin admin) {
    	return adminRepository.save(admin);
    }

    // Update admin by id
    public Admin updateAdmin(Admin admin) {
            return adminRepository.save(admin);
    }

    // Delete admin by id
    public void deleteAdmin(int id) {
            adminRepository.deleteById(id);
    }
}
