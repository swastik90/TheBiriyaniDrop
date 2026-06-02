package com.tbd.TheBiriyaniDrop.UserModule.DTO;

import com.tbd.TheBiriyaniDrop.Common.Enity.BaseEntity;
import com.tbd.TheBiriyaniDrop.UserModule.Enum.Role;
import com.tbd.TheBiriyaniDrop.UserModule.Enum.UserStatus;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
public class UserDto extends BaseEntity {

    private Long id;

    private String uuid;

    private String fullName;

    private String email;

    private String phoneNumber;

    private String password;

    private Role role;

    private UserStatus status;

    private Boolean isEmailVerified = false;

    private Boolean isPhoneVerified = false;

    private LocalDateTime lastLoginAt;
}