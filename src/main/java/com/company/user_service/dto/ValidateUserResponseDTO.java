package com.company.user_service.dto;

import com.company.user_service.entity.enums.Role;
import com.company.user_service.entity.enums.UserStatus;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ValidateUserResponseDTO {

    private boolean valid;
    private String employeeId;
    private Set<Role> roles;
    private UserStatus status;
}
