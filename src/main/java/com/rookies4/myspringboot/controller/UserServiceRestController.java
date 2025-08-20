package com.rookies4.myspringboot.controller;


import com.rookies4.myspringboot.controller.dto.UserDTO;
import com.rookies4.myspringboot.repository.UserRepository;
import com.rookies4.myspringboot.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor//final이 붙은 변수들의 생성자 자동 생성
@RequestMapping("/api/users")
public class UserServiceRestController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserDTO.UserResponse> create
            (@Valid @RequestBody UserDTO.UserCreateRequest request){

        UserDTO.UserResponse createdUser = userService.createuser(request);
        return ResponseEntity.ok(createdUser);

    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO.UserResponse> getUserById(@PathVariable Long id){
        UserDTO.UserResponse userById = userService.getUserById(id);

        return ResponseEntity.ok(userById);
    }

    @GetMapping
    public ResponseEntity<List<UserDTO.UserResponse>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PatchMapping("/{email}/")
    public ResponseEntity<UserDTO.UserResponse> updateUser(@PathVariable String email,
                                                           @Valid @RequestBody UserDTO.UserUpdateRequest request){
        UserDTO.UserResponse updateUser = userService.updateUser(email, request);

        return ResponseEntity.ok(updateUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

}
