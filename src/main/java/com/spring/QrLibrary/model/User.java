package com.spring.QrLibrary.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String email;
    private String gender;
    private String age;
    private String registerNo;
    private String department;
    private String number;
    private String password;

    public User() {
    }

    public User(
            String username,
            String email,
            String gender,
            String age,
            String registerNo,
            String department,
            String number,
            String password) {
        this.username = username;
        this.email = email;
        this.gender = gender;
        this.age = age;
        this.registerNo = registerNo;
        this.department = department;
        this.number = number;
        this.password = password;
    }

}
