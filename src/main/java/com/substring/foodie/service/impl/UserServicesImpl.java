package com.substring.foodie.service.impl;

import com.substring.foodie.dto.UserDto;
import com.substring.foodie.repository.UserRepo;
import com.substring.foodie.service.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServicesImpl implements UserService {

   private UserRepo userRepo;

 @Override
 public UserDto saveUser(UserDto userDto) {
    // TODO generate id for user 
      
    userDto.setId(UUID.randomUUID().toString());
    



    return null; 
 }

 @Override
 public UserDto updateUser(UserDto userDto, String userId) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'updateUser'");
 }

 @Override
 public List<UserDto> getAll() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getAll'");
 }

 @Override
 public List<UserDto> getUserByName(String userName) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getUserByName'");
 }

 @Override
 public List<UserDto> getUserByEmail(String email) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getUserByEmail'");
 }

 @Override
 public UserDto getUserById(String userId) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'getUserById'");
 }

 @Override
 public void deleteUser(String userId) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'deleteUser'");
 }

 @Override
 public List<UserDto> searchUserName(String keyword) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'searchUserName'");
 } 

















    // private UserRepo userRepo;

    // public UserServicesImpl(UserRepo userRepo) {
    //     this.userRepo = userRepo;
    // }

    // @Override
    // public User savedUser(User user) {
    //     user.setId(UUID.randomUUID().toString());
    //     User savedEntity = userRepo.save(user);
    //     return savedEntity;
    // }

}
