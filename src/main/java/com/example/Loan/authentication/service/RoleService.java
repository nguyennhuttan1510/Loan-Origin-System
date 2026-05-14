package com.example.Loan.authentication.service;

import com.example.Loan.authentication.model.Role;
import com.example.Loan.authentication.repository.RoleRepository;
import com.example.Loan.core.exception.BadRequestException;
import com.example.Loan.core.exception.ErrorCode;
import com.example.Loan.user.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository repository;

    public List<Role> getRolesAssignment(User user) throws BadRequestException {
        if(user == null) throw  new BadRequestException(ErrorCode.UNAUTHENTICATED);
        return repository.findLowLevelRolesByUserRoles(user.getHighestPriorityRole(), user.getRoles().stream().map(Role::getDepartment).toList());
    }

    public List<Role> getAllById(List<Long> ids) {
        return repository.findAllById(ids);
    }


}
