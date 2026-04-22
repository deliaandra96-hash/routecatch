package com.routecatch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import com.routecatch.dto.UserRequestDTO;
import com.routecatch.dto.UserResponseDTO;
import com.routecatch.entity.User;
import com.routecatch.repository.UserRepository;
import com.routecatch.service.impl.UserServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock

    private UserRepository userRepository;

    @InjectMocks
    UserServiceImpl userService ;

    @Test
    void createUser_success(){
        UserRequestDTO requestDTO = new UserRequestDTO("Delia","delia@email.com") ;

        User user = new User();
        user.setId(1L);
        user.setName("Delia");
        user.setEmail("delia@email.com");

        when(userRepository.save(any(User.class))).thenReturn(user);

        UserResponseDTO response = userService.createUser(requestDTO);

        assertEquals("Delia", response.name());
        assertEquals("delia@email.com", response.email());
        assertEquals(1L, response.id());

        verify(userRepository).save(any(User.class));

    }
}
