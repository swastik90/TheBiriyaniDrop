package com.tbd.TheBiriyaniDrop.AuthModule.Service;

import com.tbd.TheBiriyaniDrop.AuthModule.DTO.RegisterInfoDto;
import com.tbd.TheBiriyaniDrop.UserModule.DTO.UserDto;
import com.tbd.TheBiriyaniDrop.UserModule.Service.UserServiceImpl;
import lombok.extern.log4j.Log4j;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Log4j2
@Service
public class RegisterService {

    @Autowired
    private UserServiceImpl userService;

    public String registerUser(RegisterInfoDto registerInfo){

        log.info("userDetails enterd are : {}",registerInfo.toString());

        if (registerInfo.getEmail() == null || registerInfo.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("email is required");
        }

        UserDto user = new UserDto();
        user.setFullName(registerInfo.getFullName());
        user.setEmail(registerInfo.getEmail());
        user.setPassword(registerInfo.getPassword());
        user.setPhoneNumber(registerInfo.getPhoneNumber());

        userService.createUser(user);

        return "User registered Successfully";
    }
}
