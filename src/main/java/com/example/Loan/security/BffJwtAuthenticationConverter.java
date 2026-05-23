package com.example.Loan.security;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * Converts a validated JWT into a Spring Security Authentication.
 *
 * The BFF no longer maintains a local user table — identity is fully delegated
 * to the auth-service. Roles/authorities are read directly from the JWT claims.
 * The principal is the JWT subject (UUID string from user-service).
 */
@Component
public class BffJwtAuthenticationConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        Collection<SimpleGrantedAuthority> authorities = extractAuthorities(jwt);
        // Principal is the subject string (user UUID from user-service)
        return new UsernamePasswordAuthenticationToken(jwt.getSubject(), null, authorities);
    }

    private Collection<SimpleGrantedAuthority> extractAuthorities(Jwt jwt) {
        List<String> roles = jwt.getClaimAsStringList("roles");
        if (roles == null) return Collections.emptyList();
        return roles.stream().map(SimpleGrantedAuthority::new).toList();
    }
}
