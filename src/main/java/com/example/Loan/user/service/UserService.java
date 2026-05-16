package com.example.Loan.user.service;

import com.example.Loan.authentication.model.Role;
import com.example.Loan.authentication.service.RoleService;
import com.example.Loan.core.exception.BadRequestException;
import com.example.Loan.core.exception.ErrorCode;
import com.example.Loan.user.dto.ChangePasswordRequest;
import com.example.Loan.user.dto.UpdateStaffRequest;
import com.example.Loan.user.dto.UserRequest;
import com.example.Loan.user.mapper.UserMapper;
import com.example.Loan.user.mapper.UserStructMapper;
import com.example.Loan.user.model.User;
import com.example.Loan.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final UserStructMapper userStructMapper;
    private final RoleService roleService;

    public User register(User user) {
        return userRepository.save(user);
    }

    public User getUser(UserRequest userRequest) {
        return userRepository.findByPhoneNumberAndNationalId(userRequest.getPhoneNumber(), userRequest.getNationalId());
    }

    public User getUser(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Not found"));
    }

    public User getUser(String username) {
        return userRepository.findByUsername(username);
    }

    public List<User> getStaffs(Authentication authentication) throws BadRequestException {
        User user = (User) authentication.getPrincipal();
        if (user == null) throw new BadRequestException(ErrorCode.UNAUTHENTICATED);
        return userRepository.findStaffWithLowLevelRole(user.getHighestPriorityRole(), user.getRoles().stream().map(Role::getDepartment).toList());
    }

    @Transactional
    public User updateStaff(Long id, UpdateStaffRequest payload, Authentication authentication) throws BadRequestException {
        User auth = (User) authentication.getPrincipal();
        if (auth == null) throw new BadRequestException(ErrorCode.UNAUTHENTICATED);
        User staff = getUser(id);
        staff.setRoles(new HashSet<>(roleService.getAllById(payload.getRoles())));
//        staff.setActive(payload.getActive());
        var result = userStructMapper.updateStaffFromDto(payload, staff);
        return userRepository.save(result);
    }

    public void deleteStaff(Long id, Authentication authentication) throws BadRequestException {
        User auth = (User) authentication.getPrincipal();
        if (auth == null) throw new BadRequestException(ErrorCode.UNAUTHENTICATED);
        userRepository.deleteById(id);
    }

    public User changePassword(User user, ChangePasswordRequest payload) {
        user.setPassword(payload.getNewPassword());
        return userRepository.save(user);
    }

    public Boolean checkUserExiting(UserRequest userRequest) {
        return userRepository.existsUserByPhoneNumberAndNationalId(userRequest.getPhoneNumber(), userRequest.getNationalId());
    }

    /** Look up client user by phone+nationalId, or create a new record if not found. */
    public User getOrRegister(UserRequest userRequest) {
        if (Boolean.TRUE.equals(checkUserExiting(userRequest))) {
            return getUser(userRequest);
        }
        User user = new User();
        // Password placeholder — authentication is handled by auth-service, not BFF
        user.setPassword("__managed_by_auth_service__");
        user.createUser(userRequest);
        return register(user);
    }

}
