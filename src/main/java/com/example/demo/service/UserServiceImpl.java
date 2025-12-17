package com.example.demo.service;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.model.UpdateUserRequest;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    
    public UserServiceImpl(UserRepository userRepository){
     this.userRepository=userRepository;
    }
    
    @Override
    public User createUser(User user){
        return userRepository.save(user);
    }
    @Override
    public List<User> getAllUsers(){
    return userRepository.findAll();
    }
    @Override
    public User getUserById(Integer id){
    return userRepository.findById(id).orElse(null);
    }
    @Override
    public User updateUser(UpdateUserRequest request){
        User user = userRepository.findById(request.getId()).orElse(null);
        if(user == null){
            User newUser = new User();
            newUser.setId(request.getId());
            newUser.setName(request.getName());
            newUser.setEmail(request.getEmail());
            return userRepository.save(newUser);
        }
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        return userRepository.save(user);
    }
    @Override
    public void deactivateUser(Integer id){
        User user =userRepository.findById(id).orElse(null);
        if(user !=null){
            user.setIsDeActive();
            userRepository.save(user);
        }
    }
}