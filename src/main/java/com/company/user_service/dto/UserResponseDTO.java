package com.company.user_service.dto;

import com.company.user_service.entity.enums.Role;
import com.company.user_service.entity.enums.UserStatus;
import com.company.user_service.entity.enums.UserType;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDTO {

    private String employeeId;
    private String email;
    private String fullName;
    private UserType userType;
    private UserStatus status;
    private Set<Role> roles;
}
