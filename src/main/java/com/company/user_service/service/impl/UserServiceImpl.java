package com.company.user_service.service.impl;

import com.company.user_service.dto.CreateUserRequestDTO;
import com.company.user_service.dto.LoginResponseDTO;
import com.company.user_service.dto.UserResponseDTO;
import com.company.user_service.dto.ValidateUserResponseDTO;
import com.company.user_service.entity.User;
import com.company.user_service.entity.enums.Role;
import com.company.user_service.entity.enums.UserStatus;
import com.company.user_service.exception.BusinessException;
import com.company.user_service.exception.UserErrorCodes;
import com.company.user_service.util.JwtUtil;
import com.company.user_service.repository.UserRepository;
import com.company.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;

    @Override
    public UserResponseDTO createUser(CreateUserRequestDTO request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException(
                    UserErrorCodes.USER_ALREADY_EXISTS,
                    "User with this email already exists"
            );
        }

        if (userRepository.existsByEmployeeId(request.getEmployeeId())) {
            throw new BusinessException(
                    UserErrorCodes.USER_ALREADY_EXISTS,
                    "User with this employee ID already exists"
            );
        }

        User user = User.builder()
                .employeeId(request.getEmployeeId())
                .email(request.getEmail())
                .password(request.getPassword()) // simple password
                .fullName(request.getFullName())
                .userType(request.getUserType())
                .status(UserStatus.ACTIVE)
                .roles(Set.of(Role.EMPLOYEE)) // default role
                .build();

        User savedUser = userRepository.save(user);
        return mapToResponse(savedUser);
    }

    @Override
    public ValidateUserResponseDTO validateUser(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException(
                        UserErrorCodes.USER_NOT_FOUND,
                        "User not found"
                ));

        if (!user.getPassword().equals(password)) {
            throw new BusinessException(
                    UserErrorCodes.INVALID_PASSWORD,
                    "Invalid password"
            );
        }

        if (user.getStatus() == UserStatus.INACTIVE) {
            throw new BusinessException(
                    UserErrorCodes.USER_INACTIVE,
                    "User is inactive"
            );
        }

        return ValidateUserResponseDTO.builder()
                .valid(true)
                .employeeId(user.getEmployeeId())
                .roles(user.getRoles())
                .status(user.getStatus())
                .build();
    }

    @Override
    public UserResponseDTO getUserByEmail(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException(
                        UserErrorCodes.USER_NOT_FOUND,
                        "User not found"
                ));

        return mapToResponse(user);
    }

    @Override
    public UserResponseDTO getUserByEmployeeId(String employeeId) {

        User user = userRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new BusinessException(
                        UserErrorCodes.USER_NOT_FOUND,
                        "User not found"
                ));

        return mapToResponse(user);
    }

    private UserResponseDTO mapToResponse(User user) {
        return UserResponseDTO.builder()
                .employeeId(user.getEmployeeId())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .userType(user.getUserType())
                .status(user.getStatus())
                .roles(user.getRoles())
                .build();
    }

//    @Override
//    public LoginResponseDTO login(String email, String password) {
//
//        User user = userRepository.findByEmail(email)
//                .orElseThrow(() -> new BusinessException(
//                        UserErrorCodes.USER_NOT_FOUND,
//                        "User not found"
//                ));
//
//        if (!user.getPassword().equals(password)) {
//            throw new BusinessException(
//                    UserErrorCodes.INVALID_PASSWORD,
//                    "Invalid password"
//            );
//        }
//
//        if (user.getStatus() == UserStatus.INACTIVE) {
//            throw new BusinessException(
//                    UserErrorCodes.USER_INACTIVE,
//                    "User is inactive"
//            );
//        }
//
//        String token = jwtUtil.generateToken(
//                user.getEmail(),
//                Map.of(
//                        "roles", user.getRoles(),
//                        "employeeId", user.getEmployeeId()
//                )
//        );
//
//        return LoginResponseDTO.builder()
//                .token(token)
//                .build();
//    }

    @Override
    public LoginResponseDTO login(String email, String password) {

        System.out.println("DEBUG: login() called");
        System.out.println("DEBUG: email = " + email);
        System.out.println("DEBUG: password = " + password);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new BusinessException(
                        UserErrorCodes.USER_NOT_FOUND,
                        "User not found"
                ));

        System.out.println("DEBUG: user found = " + user.getEmail());
        System.out.println("DEBUG: roles = " + user.getRoles());

        if (!user.getPassword().equals(password)) {
            throw new BusinessException(
                    UserErrorCodes.INVALID_PASSWORD,
                    "Invalid password"
            );
        }

        String token = jwtUtil.generateToken(
                user.getEmail(),
                Map.of(
                        "roles", user.getRoles()
                                .stream()
                                .map(Enum::name)
                                .toList(),
                        "employeeId", user.getEmployeeId()
                )
        );

        System.out.println("DEBUG: token generated");

        return LoginResponseDTO.builder()
                .token(token)
                .build();
    }

}
