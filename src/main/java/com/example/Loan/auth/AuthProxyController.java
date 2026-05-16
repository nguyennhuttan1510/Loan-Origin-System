package com.example.Loan.auth;

import com.example.Loan.auth.dto.AuthServiceResponse;
import com.example.Loan.auth.dto.LogoutRequest;
import com.example.Loan.auth.dto.RefreshRequest;
import com.example.Loan.util.CookieUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class AuthProxyController {

    private final RestClient authServiceClient;
    private final CookieUtil cookieUtil;

    /** Login: forward body → auth-service, set httpOnly cookie */
    @PostMapping("/api/auth/login")
    public ResponseEntity<Void> login(@RequestBody Map<String, Object> body,
                                      HttpServletResponse response) {
        AuthServiceResponse auth = authServiceClient.post()
            .uri("/api/v1/auth/login")
            .body(body)
            .retrieve()
            .body(AuthServiceResponse.class);

        applyTokenCookies(response, auth);
        return ResponseEntity.ok().build();
    }

    /** Register end-user: forward body → auth-service, set cookie (auto-login) */
    @PostMapping("/api/auth/register/end-user")
    public ResponseEntity<Void> registerEndUser(@RequestBody Map<String, Object> body,
                                                HttpServletResponse response) {
        AuthServiceResponse auth = authServiceClient.post()
            .uri("/api/v1/auth/register/end-user")
            .body(body)
            .retrieve()
            .body(AuthServiceResponse.class);

        applyTokenCookies(response, auth);
        return ResponseEntity.ok().build();
    }

    /**
     * Refresh: extract refresh_token cookie → send as JSON body to auth-service
     * → rotate both cookies
     */
    @PostMapping("/api/auth/refresh")
    public ResponseEntity<Void> refresh(HttpServletRequest request,
                                        HttpServletResponse response) {
        String refreshToken = cookieUtil.getRefreshToken(request)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "No refresh token cookie"));

        AuthServiceResponse auth = authServiceClient.post()
            .uri("/api/v1/auth/refresh")
            .body(new RefreshRequest(refreshToken))
            .retrieve()
            .body(AuthServiceResponse.class);

        applyTokenCookies(response, auth);
        return ResponseEntity.ok().build();
    }

    /**
     * Logout: forward access_token as Bearer header + refresh_token as body
     * → auth-service blacklists jti + revokes refresh token → BFF clears cookies
     */
    @PostMapping("/api/auth/logout")
    public ResponseEntity<Void> logout(HttpServletRequest request,
                                       HttpServletResponse response) {
        String accessToken  = cookieUtil.getAccessToken(request).orElse(null);
        String refreshToken = cookieUtil.getRefreshToken(request).orElse(null);

        if (accessToken != null && refreshToken != null) {
            authServiceClient.post()
                .uri("/api/v1/auth/logout")
                .header("Authorization", "Bearer " + accessToken)
                .body(new LogoutRequest(refreshToken))
                .retrieve()
                .toBodilessEntity();
        }

        cookieUtil.clearAuthCookies(response);
        return ResponseEntity.ok().build();
    }

    /**
     * Change password: forward Bearer + body → auth-service
     * auth-service revokes all sessions → BFF clears cookies → user must re-login
     */
    @PostMapping("/api/auth/change-password")
    public ResponseEntity<Void> changePassword(@RequestBody Map<String, Object> body,
                                               HttpServletRequest request,
                                               HttpServletResponse response) {
        String accessToken = cookieUtil.getAccessToken(request)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Not authenticated"));

        authServiceClient.post()
            .uri("/api/v1/auth/change-password")
            .header("Authorization", "Bearer " + accessToken)
            .body(body)
            .retrieve()
            .toBodilessEntity();

        cookieUtil.clearAuthCookies(response);
        return ResponseEntity.ok().build();
    }

    // ── private ──────────────────────────────────────────────────────────────

    private void applyTokenCookies(HttpServletResponse response, AuthServiceResponse auth) {
        if (auth == null || auth.getData() == null) return;
        cookieUtil.setAccessTokenCookie(response, auth.getData().getAccessToken());
        cookieUtil.setRefreshTokenCookie(response, auth.getData().getRefreshToken());
    }
}
