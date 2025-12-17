package com.example.demo.controller;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import java.util.List;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.demo.model.UpdateUserRequest;


@RestController
public class UserController {
    private final UserService userservice;

    @Autowired
    public UserController(UserService userservice){
     this.userservice=userservice; 
    }

    @GetMapping("/users")
    public List<User> getAllUsers(){
        return userservice.getAllUsers();
    }

    @PostMapping("/adduser")
    public User addUser(@RequestBody User user){
        return userservice.createUser(user);
    }
    @PostMapping("/updateuser")
    public User updateUser(@RequestBody User user){
        UpdateUserRequest request= new UpdateUserRequest();
        request.setId(user.getId());
        request.setName(user.getName());
        request.setEmail(user.getEmail());
        return userservice.updateUser(request);
    }
    @GetMapping("/serviceusers")
    public List<User> getUsersFromService(){
        return userservice.getAllUsers();
    }
}
