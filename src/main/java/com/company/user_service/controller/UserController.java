package com.company.user_service.controller;

import com.company.user_service.common.ApiResponse;
import com.company.user_service.dto.CreateUserRequestDTO;
import com.company.user_service.dto.LoginRequestDTO;
import com.company.user_service.dto.LoginResponseDTO;
import com.company.user_service.dto.UserResponseDTO;
import com.company.user_service.dto.ValidateUserResponseDTO;
import com.company.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // ADMIN / HR (checked later by gateway)
    @PostMapping
    public ApiResponse<UserResponseDTO> createUser(
            @RequestBody CreateUserRequestDTO request) {

        return ApiResponse.success(userService.createUser(request));
    }

    // Used by API Gateway
    @GetMapping("/validate")
    public ApiResponse<ValidateUserResponseDTO> validateUser(
            @RequestParam String email,
            @RequestParam String password) {

        return ApiResponse.success(
                userService.validateUser(email, password)
        );
    }

    @GetMapping("/email/{email}")
    public ApiResponse<UserResponseDTO> getByEmail(
            @PathVariable String email) {

        return ApiResponse.success(
                userService.getUserByEmail(email)
        );
    }

    @GetMapping("/employee/{employeeId}")
    public ApiResponse<UserResponseDTO> getByEmployeeId(
            @PathVariable String employeeId) {

        return ApiResponse.success(
                userService.getUserByEmployeeId(employeeId)
        );
    }

    @PostMapping("/login")
    public ApiResponse<LoginResponseDTO> login(
            @RequestBody LoginRequestDTO request) {

        return ApiResponse.success(
                userService.login(request.getEmail(), request.getPassword())
        );
    }

}
