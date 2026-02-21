package com.example.project_be.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project_be.Model.Admin;
import com.example.project_be.Repository.AdminRepository;


@Service
public class AdminService {
    @Autowired
    private  AdminRepository adminRepository;

    public Admin getUsernameAndPassword(Admin admin) {
        return adminRepository.findByUsernameAndPassword(admin.getUsername(),admin.getPassword());
    }
}
