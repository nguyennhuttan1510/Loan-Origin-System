package com.example.Loan.security;

import com.example.Loan.util.CookieUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.server.resource.web.BearerTokenResolver;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CookieTokenExtractor implements BearerTokenResolver {

    private final CookieUtil cookieUtil;

    @Override
    public String resolve(HttpServletRequest request) {
        // 1. Cookie (browser requests)
        return cookieUtil.getAccessToken(request)
            // 2. Authorization header fallback (Postman / API clients)
            .orElseGet(() -> fromHeader(request));
    }

    private String fromHeader(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            return header.substring(7);
        }
        return null;
    }
}
