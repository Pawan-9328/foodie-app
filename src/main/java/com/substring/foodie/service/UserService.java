package com.substring.foodie.service;


import java.util.List;

import com.substring.foodie.dto.UserDto;


public interface UserService {

    UserDto saveUser(UserDto user);
    UserDto updateUser(UserDto userDto, String userId);

    List<UserDto> getAll();
    List<UserDto> getUserByName(String userName);
    List<UserDto> getUserByEmail(String email);
    UserDto getUserById(String userId);

    void deleteUser(String userId);


    //extra operations 

    List<UserDto> searchUserName(String keyword); 
    
    

    


}
