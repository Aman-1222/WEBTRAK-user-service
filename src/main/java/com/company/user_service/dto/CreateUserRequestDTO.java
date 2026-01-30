package com.company.user_service.dto;

import com.company.user_service.entity.enums.UserType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CreateUserRequestDTO {

    private String employeeId;
    private String email;
    private String password;
    private String fullName;
    private UserType userType;
}



