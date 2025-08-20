package com.rookies4.myspringboot.controller;

import com.rookies4.myspringboot.entity.UserEntity;
import com.rookies4.myspringboot.exception.BusinessException;
import com.rookies4.myspringboot.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public List<UserEntity> getUsers(){
        return userRepository.findAll();

    }

    //id로 조회
    @PreAuthorize("hasAuthority('ROLE_USER')")
    @GetMapping("/{id}")
    public UserEntity getUser(@PathVariable Long id){
        UserEntity existUser = getExistUser(id);
        return existUser;

    }

    //Email로 조회하고 수정
    @PatchMapping("/{email}/")
    public UserEntity undateuser(@PathVariable String email,@RequestBody UserEntity userDetail) {
        UserEntity existUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException("User Not Found", HttpStatus.NOT_FOUND));
        //이름 변경
        existUser.setName(userDetail.getName());
        //db에 저장
        UserEntity updateduUser = userRepository.save(existUser);
        return updateduUser;
    }

    //삭제
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUers(@PathVariable Long id){
        UserEntity existUser = getExistUser(id);

        userRepository.delete(existUser);

        return ResponseEntity.ok("User가 삭제 되었습니다.");//build를 붙이면 응답 코드만 나감
    }

    private UserEntity getExistUser(Long id) {
        Optional<UserEntity> optionalUser = userRepository.findById(id);//Null일 수도 있으니 optional
        UserEntity existUser = optionalUser.orElseThrow(()->new BusinessException("User Not Found", HttpStatus.NOT_FOUND)); //null이면 BusinessException throw
        return existUser;
    }

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome this endpoint is not secure";
    }
}
