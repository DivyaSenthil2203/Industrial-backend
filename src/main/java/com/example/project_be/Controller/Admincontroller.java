package com.example.project_be.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.project_be.Model.Admin;
import com.example.project_be.Service.AdminService;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:5173")
public class Admincontroller {

    @Autowired
    private AdminService adminService;

    @PostMapping("/login")
    public String adminLogin(@RequestBody Admin admin) {

        Admin ischeck = adminService.getUsernameAndPassword(admin);

        if (ischeck == null) {
            return "FAIL";
        }
        return "SUCCESS";
    }
    
}
