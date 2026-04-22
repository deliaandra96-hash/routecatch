package com.routecatch.service;

import com.routecatch.dto.UserRequestDTO;
import com.routecatch.dto.UserResponseDTO;
import com.routecatch.entity.User;

import java.util.List;

public interface UserService {

     UserResponseDTO createUser(UserRequestDTO dto) ;
     List<UserResponseDTO> getAllUsers();
     UserResponseDTO getUserById(Long id );
     UserResponseDTO updateUser(Long id , UserRequestDTO dto) ;
     void deleteUser(Long id) ;

     default UserResponseDTO toDTO(User user ){
         return new  UserResponseDTO(
                 user.getId(),
                 user.getName(),
                 user.getEmail()
         );
     }
}
