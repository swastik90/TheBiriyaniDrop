package com.tbd.TheBiriyaniDrop.AuthModule.DTO;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter
public class RegisterInfoDto {

    private String fullName;

    private String email;

    private String phoneNumber;

    private String password;

}
