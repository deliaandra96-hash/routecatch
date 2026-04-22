package com.routecatch.controller;


import com.routecatch.dto.UserRequestDTO;
import com.routecatch.dto.UserResponseDTO;
import com.routecatch.entity.User;
import com.routecatch.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    //Rest controller for managing users
    //Handles user creation and retrieval

    private final UserService userService ;

    @PostMapping
    public UserResponseDTO createUser(@RequestBody UserRequestDTO dto){
        return userService.createUser(dto);
    }

    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserResponseDTO getUserById(@PathVariable Long id) {
        return userService.getUserById(id) ;
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id ) {
        userService.deleteUser(id);
    }

    @PutMapping("/{id}")
    public UserResponseDTO updateUser(@PathVariable Long id , @RequestBody UserRequestDTO dto) {
        return userService.updateUser(id, dto) ;
    }

}
