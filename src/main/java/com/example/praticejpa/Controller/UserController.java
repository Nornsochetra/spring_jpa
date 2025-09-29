package com.example.praticejpa.Controller;

import com.example.praticejpa.DTO.Model.UserModel;
import com.example.praticejpa.DTO.Request.UserRequest;
import com.example.praticejpa.DTO.Response.ApiResponse.ApiResponse;
import com.example.praticejpa.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/all")
    public ApiResponse<List<UserModel>> getAllUsers() {
        return ApiResponse.<List<UserModel>>builder()
                .createdAt(LocalDateTime.now())
                .message("retrieves all user successfully")
                .status(HttpStatus.OK)
                .payload(userService.findAllUser())
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<UserModel> getUserById(@PathVariable long id) {
        return ApiResponse.<UserModel>builder()
                .createdAt(LocalDateTime.now())
                .message("retrieves user " + id + " successfully")
                .status(HttpStatus.OK)
                .payload(userService.retrieveUserById(id))
                .build();
    }

    @PostMapping
    public ApiResponse<UserModel> addUser(@RequestBody UserRequest userRequest) {
        return ApiResponse.<UserModel>builder()
                .createdAt(LocalDateTime.now())
                .message("add user successfully")
                .status(HttpStatus.CREATED)
                .payload(userService.insertUser(userRequest))
                .build();
    }

    @PutMapping("/{id}")
    public ApiResponse<UserModel> updateUser(@PathVariable long id, @RequestBody UserRequest userRequest) {
        return ApiResponse.<UserModel>builder()
                .createdAt(LocalDateTime.now())
                .message("update user successfully")
                .status(HttpStatus.OK)
                .payload(userService.updateUserById(id,userRequest))
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteUser(@PathVariable long id) {
        userService.deleteUserById(id);
        return ApiResponse.<Void>builder()
                .createdAt(LocalDateTime.now())
                .message("delete user successfully")
                .status(HttpStatus.OK)
                .build();
    }
}
