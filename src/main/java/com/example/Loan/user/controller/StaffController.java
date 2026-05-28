package com.example.Loan.user.controller;

import com.example.Loan.userservice.client.UserServiceClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/staffs")
@RequiredArgsConstructor
public class StaffController {

    private final UserServiceClient userServiceClient;

    @GetMapping
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_LOAN_OFFICER')")
    public ResponseEntity<List<Map<String, Object>>> getStaffs(
            @RequestParam(required = false) String department) {
        return ResponseEntity.ok(userServiceClient.getStaff(department));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Map<String, Object>> updateStaff(@PathVariable UUID id,
            @RequestBody Map<String, Object> payload) {
        return ResponseEntity.ok(userServiceClient.updateUser(id, payload));
    }
}
