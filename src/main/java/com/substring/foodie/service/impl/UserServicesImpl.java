package com.substring.foodie.service.impl;

import com.substring.foodie.dto.UserDto;
import com.substring.foodie.entity.User;
import com.substring.foodie.exception.ResourceNotFoundException;
import com.substring.foodie.repository.UserRepo;
import com.substring.foodie.service.UserService;
import com.substring.foodie.utils.Helper;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServicesImpl implements UserService {

   private final UserRepo userRepo;

   @Override
   public UserDto saveUser(UserDto userDto) {
      // TODO generate new id for user
      userDto.setId(Helper.generateRandomId());
      User user = convertUserDtoToUser(userDto);
      // save the user to database
      User savedUser = userRepo.save(user);
      return convertUserDtoToUserDto(savedUser);

   }

   @Override
   public UserDto updateUser(UserDto userDto, String userId) {
      // TODO Auto-generated method stub
      return null;
   }

   @Override
   public Page<UserDto> getAll(Pageable pageable) {
      // TODO Auto-generated method stub
      Page<User> userPage = userRepo.findAll(pageable);
      return userPage.map(user -> convertUserDtoToUserDto(user));

   }

   @Override
   public List<UserDto> getUserByName(String userName) {
      // TODO Auto-generated method stub
    return  userRepo.findByName(userName).stream().map((user)->
     convertUserDtoToUserDto(user)).toList();
      
   }

   @Override
   public UserDto getUserByEmail(String email) {
      // TODO find the user through the email
       User user = userRepo.findByEmail(email).orElseThrow(
         ()-> new ResourceNotFoundException("User Not Found!")
       );
     return convertUserDtoToUserDto(user);
        
   }

   @Override
   public UserDto getUserById(String userId) {
      // TODO Auto-generated method stub
    User user =  userRepo.findById(userId).orElseThrow(
         ()-> new ResourceNotFoundException("User not found !"));
         return convertUserDtoToUserDto(user);

   }

   @Override
   public void deleteUser(String userId) {
      // TODO Auto-generated method stub
     userRepo.findById(userId).orElseThrow(
         ()-> new ResourceNotFoundException("User not found !"));
      userRepo.deleteById(userId);

   }

   @Override
   public List<UserDto> searchUserName(String keyword) {
      // TODO Auto-generated method stub
      throw new UnsupportedOperationException("Unimplemented method 'searchUserName'");
   }

   private User convertUserDtoToUser(UserDto userDto) {
      User user = new User();
      user.setId(userDto.getId());
      user.setName(userDto.getName());
      user.setEmail(userDto.getEmail());
      user.setPassword(userDto.getPassword());
      user.setPhoneNumber(userDto.getPhoneNumber());
      user.setAddress(userDto.getAddress());

      return user;

   }

   private UserDto convertUserDtoToUserDto(User user) {
      UserDto userDto = new UserDto();

      userDto.setId(user.getId());
      userDto.setName(user.getName());
      userDto.setEmail(user.getEmail());
      userDto.setPassword(user.getPassword());
      userDto.setPhoneNumber(user.getPhoneNumber());
      userDto.setAddress(user.getAddress());

      return userDto;

   }

   

   // private UserRepo userRepo;

   // public UserServicesImpl(UserRepo userRepo) {
   // this.userRepo = userRepo;
   // }

   // @Override
   // public User savedUser(User user) {
   // user.setId(UUID.randomUUID().toString());
   // User savedEntity = userRepo.save(user);
   // return savedEntity;
   // }

}
