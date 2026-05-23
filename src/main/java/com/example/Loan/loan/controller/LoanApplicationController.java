package com.example.Loan.loan.controller;

import com.example.Loan.loan.dto.ApplicationRequest;
import com.example.Loan.loan.dto.ApplicationResponse;
import com.example.Loan.loan.dto.PosApplicationRequest;
import com.example.Loan.loan.dto.SelfApplicationRequest;
import com.example.Loan.loan.dto.StaffApplicationRequest;
import com.example.Loan.loan.dto.UpdateApplicationRequest;
import com.example.Loan.loan.service.ApplicationService;
import com.example.Loan.utils.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/loan-application")
@RequiredArgsConstructor
public class LoanApplicationController {

    private final ApplicationService applicationService;

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create/self")
    public ResponseEntity<ApiResponse<ApplicationResponse>> createSelfApplication(
            @Valid @RequestBody SelfApplicationRequest request,
            @AuthenticationPrincipal Jwt jwt) {
        try {
            UUID borrowerId = UUID.fromString(jwt.getClaimAsString("userId"));
            return ResponseEntity.ok(new ApiResponse<>(true, "create success", null,
                    applicationService.createSelfApplication(request, borrowerId)));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        }
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','SALES_STAFF','SALES_MANAGER')")
    @PostMapping("/create/staff")
    public ResponseEntity<ApiResponse<ApplicationResponse>> createStaffApplication(
            @Valid @RequestBody StaffApplicationRequest request,
            @AuthenticationPrincipal Jwt jwt) {
        try {
            UUID staffId = UUID.fromString(jwt.getClaimAsString("userId"));
            return ResponseEntity.ok(new ApiResponse<>(true, "create success", null,
                    applicationService.createStaffApplication(request, staffId)));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        }
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','SALES_STAFF','SALES_MANAGER')")
    @PostMapping("/create/pos")
    public ResponseEntity<ApiResponse<ApplicationResponse>> createPosApplication(
            @Valid @RequestBody PosApplicationRequest request,
            @AuthenticationPrincipal Jwt jwt) {
        try {
            UUID operatorId = UUID.fromString(jwt.getClaimAsString("userId"));
            return ResponseEntity.ok(new ApiResponse<>(true, "create success", null,
                    applicationService.createPosApplication(request, operatorId)));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        }
    }

    @PreAuthorize("permitAll")
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<ApplicationResponse>> createApplication(@Valid @RequestBody ApplicationRequest applicationRequest, Authentication authentication) {
        try {
            return ResponseEntity.ok().body(new ApiResponse<>(true, "create success", null, applicationService.createApplication(applicationRequest)));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        }
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','SALES_STAFF','SALES_MANAGER')" +
            " and hasPermission(#id, 'LOAN', 'view')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ApplicationResponse>> getApplication(Authentication authentication, @PathVariable Long id) {
        System.out.print(authentication.getPrincipal());
        try {
            return ResponseEntity.ok().body(new ApiResponse<>(true, "get success", null, applicationService.getApplicationMapper(id)));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        }
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','SALES_STAFF','SALES_MANAGER')" +
            " and hasPermission(#id, 'LOAN', 'view')")
    @PostMapping("/{id}/submit")
    public ResponseEntity<ApiResponse<ApplicationResponse>> submit(@PathVariable Long id) {
        try {
            return ResponseEntity.ok().body(new ApiResponse<>(true, "submit success", null, applicationService.submitApplication(id)));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        }
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','SALES_STAFF','SALES_MANAGER')" +
            " and hasPermission(#id, 'LOAN', 'view')")
    @PostMapping("/{id}/documents/upload")
    public ResponseEntity<ApiResponse<ApplicationResponse>> uploadDocument(@PathVariable Long id, @RequestBody String[] documents) {

        try {
            return ResponseEntity.ok().body(new ApiResponse<>(true, "upload success", null, applicationService.uploadDocument(id, documents)));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        }
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','SALES_STAFF','SALES_MANAGER')" +
            " and hasPermission(#id, 'LOAN', 'view')")
    @PostMapping("/{id}/update")
    public ResponseEntity<ApiResponse<ApplicationResponse>> updateApplication(@PathVariable Long id, @RequestBody UpdateApplicationRequest payload) {
        try {
            return ResponseEntity.ok().body(new ApiResponse<>(true, "update success", null, applicationService.updateApplication(id, payload)));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        }
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','SALES_STAFF','SALES_MANAGER')" +
            " and hasPermission(#id, 'LOAN', 'view')")
    @PostMapping("/{id}/change-status")
    public ResponseEntity<ApiResponse<ApplicationResponse>> fillDataEntry(@PathVariable Long id) {
        try {
            return ResponseEntity.ok().body(new ApiResponse<>(true, "change und success", null, applicationService.sendApplicationDataToUnd(id)));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        }
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','SALES_STAFF','SALES_MANAGER')" +
            " and hasPermission(#id, 'LOAN', 'view')")
    @PostMapping("/{id}/approved")
    public ResponseEntity<ApiResponse<ApplicationResponse>> approvedManualCondition(@PathVariable Long id) {
        try {
            return ResponseEntity.ok().body(new ApiResponse<>(true, "approved success", null, applicationService.approveManualCondition(id)));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        }
    }
}
