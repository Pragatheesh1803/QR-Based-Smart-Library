package com.spring.QrLibrary.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/student")
public class StudentController {

    @GetMapping("/login")
    public String studentLoginPage() {
        return "redirect:/user-login.html";
    }

    @GetMapping("/register")
    public String studentRegisterPage() {
        return "redirect:/user-register.html";
    }
    
}
