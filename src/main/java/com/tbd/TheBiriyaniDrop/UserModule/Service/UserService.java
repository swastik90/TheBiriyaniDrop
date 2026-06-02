package com.tbd.TheBiriyaniDrop.UserModule.Service;


import com.tbd.TheBiriyaniDrop.UserModule.DTO.UserDto;

public interface UserService {

UserDto createUser(UserDto userDto);
UserDto updateUser(UserDto userDto);
boolean updatePassword(String password);
}
