package com.substring.foodie.service;


import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import com.substring.foodie.dto.UserDto;


public interface UserService {

    UserDto saveUser(UserDto user);
    UserDto updateUser(UserDto userDto, String userId);

    Page<UserDto> getAll(Pageable pageable);   // ✅ FIXED
    List<UserDto> getUserByName(String userName);
    UserDto getUserByEmail(String email);
    UserDto getUserById(String userId);

    void deleteUser(String userId);


    //extra operations 

    List<UserDto> searchUserName(String keyword); 
    
    

    


}
