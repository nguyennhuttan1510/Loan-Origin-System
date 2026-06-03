package com.example.Loan.loan.controller;

import com.example.Loan.loan.dto.ApplicationFormDataResponse;
import com.example.Loan.loan.dto.ApplicationRequest;
import com.example.Loan.loan.dto.ApplicationResponse;
import com.example.Loan.loan.dto.PosApplicationRequest;
import com.example.Loan.loan.dto.SelfApplicationRequest;
import com.example.Loan.loan.dto.StaffApplicationRequest;
import com.example.Loan.loan.dto.UnderwritingApproveRequest;
import com.example.Loan.loan.dto.UnderwritingDetailResponse;
import com.example.Loan.loan.dto.UnderwritingListItemResponse;
import com.example.Loan.loan.dto.UnderwritingRejectRequest;
import com.example.Loan.loan.dto.UpdateApplicationRequest;
import com.example.Loan.loan.model.Application;
import com.example.Loan.loan.service.ApplicationService;
import com.example.Loan.utils.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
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

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','SALES_STAFF','SALES_MANAGER','CREDIT_MANAGER','RISK_MANAGER')" +
            " and hasPermission(#id, 'LOAN', 'view')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ApplicationFormDataResponse>> getApplication(@PathVariable Long id) {
        try {
            return ResponseEntity.ok().body(new ApiResponse<>(true, "get success", null, applicationService.getApplicationFormData(id)));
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

    // ── Underwriting Dashboard ─────────────────────────────────────────────────

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','CREDIT_MANAGER','RISK_MANAGER')")
    @GetMapping("/underwriting/queue")
    public ResponseEntity<ApiResponse<Page<UnderwritingListItemResponse>>> getUnderwritingQueue(
            @PageableDefault(size = 20, sort = "createdAt") Pageable pageable,
            @RequestParam(required = false) Application.ApplicationStatus status) {
        try {
            Page<UnderwritingListItemResponse> result = applicationService.listUnderwritingQueue(pageable, status);
            return ResponseEntity.ok(new ApiResponse<>(true, "ok", null, result));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        }
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','CREDIT_MANAGER','RISK_MANAGER')")
    @GetMapping("/{id}/underwriting-detail")
    public ResponseEntity<ApiResponse<UnderwritingDetailResponse>> getUnderwritingDetail(@PathVariable Long id) {
        try {
            UnderwritingDetailResponse result = applicationService.getUnderwritingDetail(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "ok", null, result));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        }
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','CREDIT_MANAGER','RISK_MANAGER')" +
            " and hasPermission(#id, 'LOAN', 'approve')")
    @PostMapping("/{id}/underwriting/approve")
    public ResponseEntity<ApiResponse<UnderwritingDetailResponse>> underwritingApprove(
            @PathVariable Long id,
            @Valid @RequestBody UnderwritingApproveRequest request,
            @AuthenticationPrincipal Jwt jwt) {
        try {
            UUID reviewerId = UUID.fromString(jwt.getClaimAsString("userId"));
            UnderwritingDetailResponse result = applicationService.approveUnderwriting(id, request, reviewerId);
            return ResponseEntity.ok(new ApiResponse<>(true, "approved", null, result));
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        }
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','ADMIN','CREDIT_MANAGER','RISK_MANAGER')" +
            " and hasPermission(#id, 'LOAN', 'approve')")
    @PostMapping("/{id}/underwriting/reject")
    public ResponseEntity<ApiResponse<UnderwritingDetailResponse>> underwritingReject(
            @PathVariable Long id,
            @Valid @RequestBody UnderwritingRejectRequest request,
            @AuthenticationPrincipal Jwt jwt) {
        try {
            UUID reviewerId = UUID.fromString(jwt.getClaimAsString("userId"));
            UnderwritingDetailResponse result = applicationService.rejectUnderwriting(id, request, reviewerId);
            return ResponseEntity.ok(new ApiResponse<>(true, "rejected", null, result));
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, e.getMessage(), null, null));
        }
    }
}
