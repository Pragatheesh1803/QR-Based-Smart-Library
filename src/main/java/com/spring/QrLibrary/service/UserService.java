package com.spring.QrLibrary.service;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.spring.QrLibrary.dto.UserLoginRequest;
import com.spring.QrLibrary.dto.UserRegisterRequest;
import com.spring.QrLibrary.model.User;
import com.spring.QrLibrary.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    public UserRepository userRepository;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public User userRegister(UserRegisterRequest request, String password) {
        request.setPassword(passwordEncoder.encode(password));
        User user = new User(
                request.getUsername(),
                request.getEmail(),
                request.getGender(),
                request.getAge(),
                request.getRegisterNo(),
                request.getDepartment(),
                request.getNumber(),
                request.getPassword());
        return userRepository.save(user);
    }

    public User loginAsUser(UserLoginRequest request, HttpSession session) {
        User user = userRepository.findByEmail(request.getEmail());
        if (user == null) {
            throw new RuntimeException("No Data Found");
        }
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid Credentials");
        }
        session.setAttribute("user_email", user.getEmail());
        return user;
    }

    public User userHome(HttpSession session) {
        String email = (String) session.getAttribute("user_email");
        User user = userRepository.findByEmail(email);
        return user;
    }

}
