package com.example.Loan.security;

import com.example.Loan.user.model.User;
import com.example.Loan.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BffJwtAuthenticationConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    private final UserRepository userRepository;

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        String username = jwt.getSubject();
        User user = userRepository.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("BFF user not found for JWT subject: " + username);
        }
        return new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
    }
}
