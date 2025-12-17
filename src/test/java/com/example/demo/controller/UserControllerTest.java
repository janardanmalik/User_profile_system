package com.example.demo.controller;
import com.example.demo.model.User;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import com.example.demo.controller.UserController;
import org.springframework.boot.test.mock.mockito.MockBean;
import com.example.demo.service.UserService;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
public class UserControllerTest {
 @Autowired
 private MockMvc mockMvc;
 @MockBean
 private UserService userService;
 @Test
 void shouldReturnAllUsers() throws Exception{
    List<User> mockUsers=List.of(new User(1,"Alice","Alice@gmail.com")
    ,new User(2,"Bob","Bob@gmail.com"));

    when(userService.getAllUsers()).thenReturn(mockUsers);
    mockMvc.perform(get("/serviceusers"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.length()").value(2))
            .andExpect(jsonPath("$[0].name").value("Alice"))
            .andExpect(jsonPath("$[1].name").value("Bob"));



 }


}
