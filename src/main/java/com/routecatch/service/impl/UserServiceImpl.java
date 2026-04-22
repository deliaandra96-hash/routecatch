package com.routecatch.service.impl;

import com.routecatch.dto.UserRequestDTO;
import com.routecatch.dto.UserResponseDTO;
import com.routecatch.entity.User;
import com.routecatch.repository.UserRepository;
import com.routecatch.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;


    @Override
    public UserResponseDTO createUser(UserRequestDTO dto) {
        //Create new users from request DTO
        User user = new User();
        user.setEmail((dto.email()));
        user.setName(dto.name());
        return toDTO(userRepository.save(user));
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this ::toDTO)
                .toList();
    }

    @Override
    public UserResponseDTO getUserById(Long id) {
        return  toDTO( userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found")));
    }

    @Override
    public UserResponseDTO updateUser(Long id, UserRequestDTO dto) {

        //Update existing user data(name & email)
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found")) ;
        user.setName(dto.name());
        user.setEmail(dto.email());

        return toDTO(userRepository.save(user));
    }

    @Override
    public void deleteUser(Long id) {
          userRepository.deleteById(id);
    }
}
