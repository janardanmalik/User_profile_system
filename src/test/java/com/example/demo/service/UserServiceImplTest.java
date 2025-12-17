package com.example.demo.service;

import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.when;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserServiceImpl;
import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class UserServiceImplTest {
    @Mock
    private UserRepository userRepository;
    @InjectMocks
    private UserServiceImpl userServiceImpl;
    @Test
    public void createUser_ShouldReturnCreatedUser(){
        User user= new User();
        user.setName("John Doe");
        user.setEmail("john@gmail.com");

        when(userRepository.save(any(User.class))).thenReturn(user);
        User createdUser = userServiceImpl.createUser(user);
        assertEquals("John Doe", createdUser.getName());
    }
}
