package com.example.Loan.user.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/me")
public class MeController {

    @GetMapping
    public ResponseEntity<Map<String, Object>> me(@AuthenticationPrincipal Jwt jwt) {
        Map<String, Object> body = new HashMap<>();
        body.put("userId",   jwt.getClaimAsString("userId"));
        body.put("username", jwt.getSubject());
        body.put("userType", jwt.getClaimAsString("userType"));
        body.put("roles",    jwt.getClaimAsStringList("roles"));
        return ResponseEntity.ok(body);
    }
}
