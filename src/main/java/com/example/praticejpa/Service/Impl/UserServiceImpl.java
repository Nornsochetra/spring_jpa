package com.example.praticejpa.Service.Impl;

import com.example.praticejpa.DTO.Model.UserModel;
import com.example.praticejpa.DTO.Request.UserRequest;
import com.example.praticejpa.Repository.UserRepository;
import com.example.praticejpa.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public List<UserModel> findAllUser() {
        return userRepository.findAll();
    }

    @Override
    public UserModel insertUser(UserRequest userRequest) {
        UserModel userModel = new UserModel();
        userModel.setUsername(userRequest.getUsername());
        userModel.setEmail(userRequest.getEmail());
        userModel.setPhone(userRequest.getPhone());
        userModel.setAge(userRequest.getAge());
        return userRepository.save(userModel);
    }

    @Override
    public UserModel updateUserById(long id, UserRequest userRequest) {
        UserModel userModel = userRepository.findById(id).orElse(null);
        userModel.setUsername(userRequest.getUsername());
        userModel.setEmail(userRequest.getEmail());
        userModel.setPhone(userRequest.getPhone());
        userModel.setAge(userRequest.getAge());
        return userRepository.save(userModel);
    }

    @Override
    public void deleteUserById(long id) {
        userRepository.deleteById(id);
    }

    @Override
    public UserModel retrieveUserById(long id) {
        return userRepository.findById(id).orElse(null);
    }
}
