package com.example.Loan.util;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Optional;

@Component
public class CookieUtil {

    public static final String ACCESS_TOKEN  = "access_token";
    public static final String REFRESH_TOKEN = "refresh_token";
    private static final int ACCESS_TTL  = 900;     // 15 min
    private static final int REFRESH_TTL = 604800;  // 7 days

    public void setAccessTokenCookie(HttpServletResponse res, String value) {
        set(res, ACCESS_TOKEN, value, ACCESS_TTL);
    }

    public void setRefreshTokenCookie(HttpServletResponse res, String value) {
        set(res, REFRESH_TOKEN, value, REFRESH_TTL);
    }

    public void clearAuthCookies(HttpServletResponse res) {
        clear(res, ACCESS_TOKEN);
        clear(res, REFRESH_TOKEN);
    }

    public Optional<String> getAccessToken(HttpServletRequest req) {
        return read(req, ACCESS_TOKEN);
    }

    public Optional<String> getRefreshToken(HttpServletRequest req) {
        return read(req, REFRESH_TOKEN);
    }

    // ── private ────────────────────────────────────────────────

    private void set(HttpServletResponse res, String name, String value, int maxAge) {
        res.addHeader("Set-Cookie",
            String.format("%s=%s; HttpOnly; Path=/; Max-Age=%d; SameSite=Strict",
                name, value, maxAge));
    }

    private void clear(HttpServletResponse res, String name) {
        res.addHeader("Set-Cookie",
            String.format("%s=; HttpOnly; Path=/; Max-Age=0; SameSite=Strict", name));
    }

    private Optional<String> read(HttpServletRequest req, String name) {
        if (req.getCookies() == null) return Optional.empty();
        return Arrays.stream(req.getCookies())
            .filter(c -> c.getName().equals(name))
            .findFirst()
            .map(Cookie::getValue);
    }
}
