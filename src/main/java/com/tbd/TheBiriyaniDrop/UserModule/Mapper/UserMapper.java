// java
package com.tbd.TheBiriyaniDrop.UserModule.Mapper;

import com.tbd.TheBiriyaniDrop.UserModule.DTO.UserDto;
import com.tbd.TheBiriyaniDrop.UserModule.Entity.User;
import org.springframework.stereotype.Component;

@Component
public final class UserMapper {

    private UserMapper() {}

    public static User toEntity(UserDto dto) {
        if (dto == null) return null;

        User user = new User();
        user.setId(dto.getId());
        user.setUuid(dto.getUuid());
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPhoneNumber(dto.getPhoneNumber());
        user.setPassword(dto.getPassword());
        user.setRole(dto.getRole());
        user.setStatus(dto.getStatus());
        user.setIsEmailVerified(dto.getIsEmailVerified());
        user.setIsPhoneVerified(dto.getIsPhoneVerified());
        user.setLastLoginAt(dto.getLastLoginAt());
        return user;
    }

    public static UserDto toDto(User user) {
        if (user == null) return null;

        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setUuid(user.getUuid());
        dto.setFullName(user.getFullName());
        dto.setEmail(user.getEmail());
        dto.setPhoneNumber(user.getPhoneNumber());
        dto.setPassword(user.getPassword());
        dto.setRole(user.getRole());
        dto.setStatus(user.getStatus());
        dto.setIsEmailVerified(user.getIsEmailVerified());
        dto.setIsPhoneVerified(user.getIsPhoneVerified());
        dto.setLastLoginAt(user.getLastLoginAt());
        return dto;
    }

    /**
     * Updates an existing entity with non-null values from DTO.
     * Useful for partial updates.
     */
    public static void updateEntityFromDto(UserDto dto, User user) {
        if (dto == null || user == null) return;

        if (dto.getUuid() != null) user.setUuid(dto.getUuid());
        if (dto.getFullName() != null) user.setFullName(dto.getFullName());
        if (dto.getEmail() != null) user.setEmail(dto.getEmail());
        if (dto.getPhoneNumber() != null) user.setPhoneNumber(dto.getPhoneNumber());
        if (dto.getPassword() != null) user.setPassword(dto.getPassword());
        if (dto.getRole() != null) user.setRole(dto.getRole());
        if (dto.getStatus() != null) user.setStatus(dto.getStatus());
        if (dto.getIsEmailVerified() != null) user.setIsEmailVerified(dto.getIsEmailVerified());
        if (dto.getIsPhoneVerified() != null) user.setIsPhoneVerified(dto.getIsPhoneVerified());
        if (dto.getLastLoginAt() != null) user.setLastLoginAt(dto.getLastLoginAt());
    }
}