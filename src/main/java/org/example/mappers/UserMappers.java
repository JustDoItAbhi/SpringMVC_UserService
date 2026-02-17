package org.example.mappers;

import org.example.dtos.UserRequestDto;
import org.example.dtos.UserResponseDto;
import org.example.entity.User;

public class UserMappers {

    public static UserResponseDto fromEntity(User user){
        UserResponseDto dto=new UserResponseDto();
        dto.setId(user.getUserId());
        dto.setName(user.getUserName());
        dto.setEmail(user.getUserEmail());
        return dto;
    }

    public static User fromRequestDto(UserRequestDto dto){
        User user=new User();
        user.setUserName(dto.getName());
        user.setUserEmail(dto.getEmail());
        user.setUserPassword(dto.getPassword());
        return user;
    }
}
