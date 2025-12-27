package com.examly.springapp.service;

import com.examly.springapp.model.Admin;

import java.util.List;
import java.util.Optional;

public interface AdminService {
    Admin addAdmin(Admin admin);
    Optional<Admin> getAdminById(Long id);
    List<Admin> getAllAdmins();
    Admin updateAdmin(Long id, Admin admin);
    void deleteAdmin(Long id);
}
