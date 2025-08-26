package com.rookies4.myspringboot.service;

import com.rookies4.myspringboot.controller.dto.UserDTO;
import com.rookies4.myspringboot.entity.UserEntity;
import com.rookies4.myspringboot.exception.BusinessException;
import com.rookies4.myspringboot.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {
    private final UserRepository userRepository;
    
    @Transactional
    public UserDTO.UserResponse createuser(UserDTO.UserCreateRequest request){
        //Email이 중복되면 BusinessException 발생 시키고 종료
        userRepository.findByEmail(request.getEmail())
                .ifPresent(enitity ->{
                    throw new BusinessException("User with this Email already exist", HttpStatus.CONFLICT);
                });

        //DTO를 entitiy로 변환
        UserEntity entity = request.toEntity();
        UserEntity savedEntity = userRepository.save(entity);

        return new UserDTO.UserResponse(savedEntity);

    }

    public UserDTO.UserResponse getUserById(Long id){
        UserEntity user = getUserExist(id);
        return new UserDTO.UserResponse(user);
    }

    public List<UserDTO.UserResponse> getAllUsers(){

        //Level 1
//        return userRepository.findAll() //List<UserEntity>
//                .stream() //Stream<UserEntity>
//                .map(entity -> new UserDTO.UserResponse(entity)) //Stream<UserDTO.UserResponse>
//                .collect(Collectors.toList()); //Stream<UserDTO.UserResponse>
        //Level2
        return userRepository.findAll() //List<UserEntity>
                .stream() //Stream<UserEntity>
                .map(UserDTO.UserResponse::new) //Stream<UserDTO.UserResponse>
                .toList(); //Stream<UserDTO.UserResponse>
    }

    //User 수정
    @Transactional
    public UserDTO.UserResponse updateUser(String email, UserDTO.UserUpdateRequest request){

        UserEntity existUser = userRepository.findByEmail(email)
                    .orElseThrow(() -> new BusinessException("User Not Found", HttpStatus.NOT_FOUND));

        //dirty read (setter 메서드만 호출하고, save() 호출하지 않아도 됨)
        existUser.setName(request.getName());

        return new UserDTO.UserResponse(existUser);

    }

    @Transactional
    public void deleteUser(Long id){
        UserEntity user = getUserExist(id);
        userRepository.delete(user);
    }


    //내부 Helpper Method
    private UserEntity getUserExist(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new BusinessException("User Not Found", HttpStatus.NOT_FOUND));
    }
}
