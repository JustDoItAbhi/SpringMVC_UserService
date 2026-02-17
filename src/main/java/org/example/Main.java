package org.example;

import org.example.config.WebConfig;
import org.example.dtos.UserRequestDto;
import org.example.dtos.UserResponseDto;
import org.example.entity.User;
import org.example.mappers.UserMappers;
import org.example.service.UserDaoImpl;
import org.example.service.iUserDao;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ApplicationContext context=new AnnotationConfigApplicationContext(WebConfig.class);

        // ✅ 2. Get the UserDao bean correctly
        iUserDao userDao = context.getBean(iUserDao.class);
        // OR if interface doesn't work:
        // iUserDao userDao = context.getBean(UserDaoImpl.class);

        // ✅ 3. Create request DTO
        UserRequestDto requestDto = new UserRequestDto();
        requestDto.setName("abhi");
        requestDto.setEmail("abhi@mail.com");
        requestDto.setPassword("123456");

        // ✅ 4. Save the user
        System.out.println("Creating user...");
        UserResponseDto responseDto = userDao.createUse(requestDto);

        if (responseDto != null) {
            System.out.println("User created successfully!");
            System.out.println("User ID: " + responseDto.getId());  // Assuming getId() exists
            System.out.println("User Email: " + responseDto.getEmail());
        } else {
            System.out.println("Failed to create user!");
        }

        // ✅ 5. Get all users
        System.out.println("\nFetching all users...");
        try {
            List<UserResponseDto> userList = userDao.getAll();
            if (userList != null && !userList.isEmpty()) {
                System.out.println("Total users: " + userList.size());
                for (UserResponseDto user : userList) {
                    System.out.println(" - " + user.getName() + " (" + user.getEmail() + ")");
                }
            } else {
                System.out.println("No users found in database.");
            }
        } catch (Exception e) {
            System.out.println("Error fetching users: " + e.getMessage());
            e.printStackTrace();
        }

        // ✅ 6. Close Spring context (optional, but good practice)
        ((AnnotationConfigApplicationContext) context).close();
    }
}