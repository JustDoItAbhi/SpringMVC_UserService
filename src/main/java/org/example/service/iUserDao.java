package org.example.service;

import org.example.dtos.UserRequestDto;
import org.example.dtos.UserResponseDto;

import java.util.List;

public interface iUserDao {
    UserResponseDto createUse(UserRequestDto dto);
    UserResponseDto getById(int id);
    List<UserResponseDto> getAll();
    boolean deleteUser(int id);
    UserResponseDto updteUser(int id,UserRequestDto dto);
}
