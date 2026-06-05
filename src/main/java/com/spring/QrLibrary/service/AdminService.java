package com.spring.QrLibrary.service;

import org.springframework.stereotype.Service;

import com.spring.QrLibrary.dto.AdminLoginRequest;
import com.spring.QrLibrary.dto.AdminLoginResponse;

@Service
public class AdminService {

    public AdminLoginResponse adminLogin(AdminLoginRequest request) {
        if ("admin".equals(request.getUsername()) && "admin".equals(request.getPassword())) {
            return new AdminLoginResponse(request.getUsername());
        }
        throw new IllegalArgumentException("Invalid Credentials");
    }

}
