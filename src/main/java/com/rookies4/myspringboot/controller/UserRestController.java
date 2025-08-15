package com.rookies4.myspringboot.controller;

import com.rookies4.myspringboot.entity.UserEntity;
import com.rookies4.myspringboot.exception.BusinessException;
import com.rookies4.myspringboot.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor//final이 붙은 변수들의 생성자 자동 생성
@RequestMapping("/api/users")
public class UserRestController {

    //Setter injection(@Autowired)
    //@Autowired
    private final UserRepository userRepository;

    //Constructor injection
//    public UserRestController(UserRepository userRepository) {
//        System.out.println("생성자 인젝션" + userRepository.getClass().getName());
//        this.userRepository = userRepository;
//    }
    //등록
    @PostMapping
    public UserEntity create(@RequestBody UserEntity user){
        return userRepository.save(user);
    }

    //전체목록
    @GetMapping
    public List<UserEntity> getUsers(){
        return userRepository.findAll();

    }

    //id로 조회
    @GetMapping("/{id}")
    public UserEntity getUser(@PathVariable Long id){
        Optional<UserEntity> optionalUser = userRepository.findById(id);//Null일 수도 있으니 optional
        UserEntity existUser = optionalUser.orElseThrow(()->new BusinessException("User Not Found", HttpStatus.NOT_FOUND)); //null이면 BusinessException throw
        return existUser;

    }
}
