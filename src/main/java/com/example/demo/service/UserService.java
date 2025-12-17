package com.example.demo.service;
import com.example.demo.model.User;
import com.example.demo.model.UpdateUserRequest;
import java.util.List;
public interface UserService {
    User createUser(User user);
    List<User> getAllUsers();
    User getUserById(Integer id);
    User updateUser(UpdateUserRequest request);
    void deactivateUser(Integer id);
}
