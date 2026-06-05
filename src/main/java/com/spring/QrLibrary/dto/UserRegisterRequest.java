package com.spring.QrLibrary.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterRequest {
    private String username;
    private String email;
    private String gender;
    private String age;
    private String registerNo;
    private String department;
    private String number;
    private String password;
}
