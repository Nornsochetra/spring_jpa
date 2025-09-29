package com.example.praticejpa.Service;

import com.example.praticejpa.DTO.Model.UserModel;
import com.example.praticejpa.DTO.Request.UserRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    List<UserModel> findAllUser();

    UserModel insertUser(UserRequest userRequest);

    UserModel updateUserById(long id, UserRequest userRequest);

    void deleteUserById(long id);

    UserModel retrieveUserById(long id);
}
