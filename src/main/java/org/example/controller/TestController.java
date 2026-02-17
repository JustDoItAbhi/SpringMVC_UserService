package org.example.controller;

import org.example.dtos.UserRequestDto;
import org.example.dtos.UserResponseDto;
import org.example.service.iUserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {

    @Autowired
    private iUserDao userDao;

    @GetMapping("/db")
    public String testDatabase() {
        try {
            UserRequestDto testUser = new UserRequestDto();
            testUser.setName("Test User");
            testUser.setEmail("test@mail.com");
            testUser.setPassword("password123");

            UserResponseDto saved = userDao.createUse(testUser);
            return "✅ Database working! Saved user with ID: " + saved.getId();
        } catch (Exception e) {
            return "❌ Database error: " + e.getMessage();
        }
    }
}