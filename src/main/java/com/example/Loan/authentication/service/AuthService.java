package com.example.Loan.authentication.service;

import com.example.Loan.authentication.dto.AuthenticationRequest;
import com.example.Loan.authentication.dto.AuthenticationResponse;
import com.example.Loan.authentication.dto.RegisterRequest;
import com.example.Loan.authentication.model.Role;
import com.example.Loan.core.exception.AppException;
import com.example.Loan.core.exception.BadRequestException;
import com.example.Loan.core.exception.ErrorCode;
import com.example.Loan.core.exception.UnauthenticateException;
import com.example.Loan.security.JwtProvider;
import com.example.Loan.user.dto.ChangePasswordRequest;
import com.example.Loan.user.dto.UserRequest;
import com.example.Loan.user.dto.UserResponse;
import com.example.Loan.user.mapper.UserMapper;
import com.example.Loan.user.model.User;
import com.example.Loan.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthService {

    private final JwtProvider jwtProvider;
    private final AuthenticationManager authManager;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final RoleService roleService;

    public AuthenticationResponse login (AuthenticationRequest payload) throws UnauthenticateException {

        User user = userService.getUser(payload.getUsername());
        //check user is active
        if(Boolean.FALSE.equals(user.getActive())) {
            throw new UnauthenticateException(ErrorCode.USER_INACTIVE);
        }

        boolean matchPassword = matchPassword(payload.getPassword(), user.getPassword());
        if(!matchPassword) {
            throw new UnauthenticateException(ErrorCode.INVALID_ACCOUNT);
        }
        String accessToken = jwtProvider.generateJwt(user);
        return AuthenticationResponse.builder()
                .accessToken(accessToken)
                .build();
    }

    public User getOrRegister(UserRequest userRequest) {
        if(Boolean.TRUE.equals(userService.checkUserExiting(userRequest))) {
            return userService.getUser(userRequest);
        }

        User user = new User();
        String passwordEncoded = passwordEncoder.encode("o0i9u8y7");
        user.setPassword(passwordEncoded);
        user.createUser(userRequest);
        return userService.register(user);
    }

    public User register(RegisterRequest registerRequest) throws BadRequestException {
        if(Boolean.TRUE.equals(userService.checkUserExiting(registerRequest))) {
            throw new BadRequestException(ErrorCode.USER_ALREADY_EXISTS);
        }

        User user = new User();
        String passwordEncoded = passwordEncoder.encode(registerRequest.getPassword());
        user.setPassword(passwordEncoded);
        user.createUser(registerRequest);

        return userService.register(user);
    }

    // High level create user low level, must be "roles"
    public User register(UserRequest userRequest, Authentication authentication) throws AppException {
        if(authentication.getPrincipal() == null) {
            throw new UnauthenticateException(ErrorCode.UNAUTHENTICATED);
        }
        User auth = (User) authentication.getPrincipal();

        if(userRequest.getRoles() == null || userRequest.getRoles().isEmpty()) {
            throw new BadRequestException(ErrorCode.INVALID_INPUT);
        }

        validateAssignRoles(auth, userRequest.getRoles());

        if(Boolean.TRUE.equals(userService.checkUserExiting(userRequest))) {
            throw new BadRequestException(ErrorCode.USER_ALREADY_EXISTS);
        }

        User user = new User();
        // TODO Make password generate and send to email client
        String passwordEncoded = passwordEncoder.encode("o0i9u8y7");
        user.setRoles(new HashSet<>(roleService.getAllById(userRequest.getRoles())));
        user.setPassword(passwordEncoded);
        user.createUser(userRequest);

        return userService.register(user);
    }

    public UserResponse changePassword(ChangePasswordRequest payload, Authentication authentication) throws AppException {
        User auth = (User) authentication.getPrincipal();

        //check authenticated
        if(auth == null) {
            throw new UnauthenticateException(ErrorCode.UNAUTHENTICATED);
        }

        //check match new password
        if(!payload.getNewPassword().equals(payload.getConfirmPassword())) {
            throw new BadRequestException(ErrorCode.INVALID_INPUT);
        }

        //check current password
        boolean match = matchPassword(payload.getOldPassword(), auth.getPassword());
        if(!match) {
            throw new UnauthenticateException(ErrorCode.INVALID_ACCOUNT);
        }

        String newPasswordEncoded = passwordEncoder.encode(payload.getNewPassword());
        payload.setNewPassword(newPasswordEncoded);
        User userUpdated = userService.changePassword(auth, payload);
        return userMapper.toDto(userUpdated);
    }

    public UserResponse getMe(Authentication authentication) throws UnauthenticateException {
        User user = (User) authentication.getPrincipal();
        if(user == null) {
            throw new UnauthenticateException(ErrorCode.UNAUTHENTICATED);
        }
        return userMapper.toDto(user);
    }

    private Boolean matchPassword(String rawPassword, String encodePassword) {
        return passwordEncoder.matches(rawPassword, encodePassword);
    }

    private void validateAssignRoles(User user, List<Long> roleIds) throws AppException {
       List<Role> assignableRoles = roleService.getRolesAssignment(user);

        Set<Long> assignableRoleIds = assignableRoles.stream()
                        .map(Role::getId)
                                .collect(Collectors.toSet());

        for (Long id : roleIds) {
            if(!assignableRoleIds.contains(id)) {
                throw new AppException(ErrorCode.FORBIDDEN);
            }
        }
    }


}
