package org.example.controller;

import jakarta.validation.Valid;
import org.example.dtos.UserRequestDto;
import org.example.dtos.UserResponseDto;
import org.example.service.iUserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private iUserDao userDao;

    @PostMapping("/create")
    public ResponseEntity<UserResponseDto> create(@RequestBody UserRequestDto dto) {
        return ResponseEntity.ok(userDao.createUse(dto));
    }

    @GetMapping("/getBYiD{id}")
    public ResponseEntity<UserResponseDto> getById(@PathVariable("id") int id) {
        return ResponseEntity.ok(userDao.getById(id));
    }
    @DeleteMapping("/deleteByID{id}")
    public ResponseEntity<Boolean> DELETE(@PathVariable("id") int id) {
        return ResponseEntity.ok(userDao.deleteUser(id));
    }
    @GetMapping("/getAll")
    public ResponseEntity<List<UserResponseDto>> getall() {
        return ResponseEntity.ok(userDao.getAll());
    }
    @PutMapping("update{id}")
    public ResponseEntity<UserResponseDto> update(@PathVariable("id") int id,@RequestBody UserRequestDto dto) {
        return ResponseEntity.ok(userDao.updteUser(id,dto));
    }
}
