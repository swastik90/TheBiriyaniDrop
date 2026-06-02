package com.tbd.TheBiriyaniDrop.UserModule.Service;


import com.tbd.TheBiriyaniDrop.UserModule.DTO.UserDto;
import com.tbd.TheBiriyaniDrop.UserModule.Entity.User;
import com.tbd.TheBiriyaniDrop.UserModule.Enum.Role;
import com.tbd.TheBiriyaniDrop.UserModule.Enum.UserStatus;
import com.tbd.TheBiriyaniDrop.UserModule.Mapper.UserMapper;
import com.tbd.TheBiriyaniDrop.UserModule.Repository.UserRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
public class UserServiceImpl implements UserService{

    private final UserRepo userRepo;

    UserServiceImpl(UserRepo userRepo ){
        this.userRepo = userRepo;
    }

    @Override
    public UserDto createUser(UserDto userDto) {

        userDto.setUuid("TBD"+UUID.randomUUID());
        userDto.setLastLoginAt(LocalDateTime.now());
        userDto.setRole(Role.USER);
        userDto.setStatus(UserStatus.ACTIVE);

        User user = userRepo.save(UserMapper.toEntity(userDto));
        userDto = UserMapper.toDto(user);

        log.info("User is created with the values : {}", userDto);

        return userDto;
    }

    @Override
    public UserDto updateUser(UserDto userDto) {
        return null;
    }

    @Override
    public boolean updatePassword(String password) {
        return false;
    }


}
