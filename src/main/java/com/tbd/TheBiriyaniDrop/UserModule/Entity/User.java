package com.tbd.TheBiriyaniDrop.UserModule.Entity;

import com.tbd.TheBiriyaniDrop.Common.Enity.BaseEntity;
import com.tbd.TheBiriyaniDrop.UserModule.Enum.Role;
import com.tbd.TheBiriyaniDrop.UserModule.Enum.UserStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter
@Setter
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String uuid;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true)
    private String phoneNumber;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role;

    @Enumerated(EnumType.STRING)
    private UserStatus status;

    private Boolean isEmailVerified = false;

    private Boolean isPhoneVerified = false;

    private LocalDateTime lastLoginAt;
}