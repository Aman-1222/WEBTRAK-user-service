package com.company.user_service.service;

import com.company.user_service.dto.CreateUserRequestDTO;
import com.company.user_service.dto.LoginResponseDTO;
import com.company.user_service.dto.UserResponseDTO;
import com.company.user_service.dto.ValidateUserResponseDTO;

public interface UserService {

    UserResponseDTO createUser(CreateUserRequestDTO request);

    ValidateUserResponseDTO validateUser(String email, String password);

    UserResponseDTO getUserByEmail(String email);

    UserResponseDTO getUserByEmployeeId(String employeeId);

    LoginResponseDTO login(String email, String password);

}
