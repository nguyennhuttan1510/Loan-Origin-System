package com.example.Loan.security;

import com.example.Loan.core.exception.JwtAuthenticationException;
import com.example.Loan.user.model.User;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.text.ParseException;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtProvider {

    private final SecretKey secretKey;

    public JwtProvider(@Value("${jwt.secret}") String secret) {
        this.secretKey = new SecretKeySpec(Base64.getDecoder().decode(secret),
                JWSAlgorithm.HS256.getName());
    }


    public String generateJwt(User user) {
        try {
            JWSSigner signer = new MACSigner(secretKey);

            SignedJWT signedJWT = new SignedJWT(new JWSHeader(JWSAlgorithm.HS256), setClaims(user));
            signedJWT.sign(signer);
            return signedJWT.serialize();
        } catch (JOSEException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }


    public JWTClaimsSet validate(String token) {
        try {
            SignedJWT signedJwt = SignedJWT.parse(token);
            JWSVerifier verifier = new MACVerifier(secretKey);

            //check sign
            if (!signedJwt.verify(verifier)) {
                throw new IllegalArgumentException("Invalid signature");
            }

            //check algorithm (optional)
            if (!signedJwt.getHeader().getAlgorithm().equals(JWSAlgorithm.HS256)) {
                throw new IllegalArgumentException("Invalid algorithm");
            }

            //check expired time
            JWTClaimsSet claim = signedJwt.getJWTClaimsSet();
            Date now = new Date();
            if (claim.getExpirationTime() == null ||
                    claim.getExpirationTime().before(now)) {
                throw new IllegalArgumentException("Token expired");
            }

            return claim;
        } catch (ParseException | JOSEException e) {
            throw new JwtAuthenticationException(e.getMessage());
        }
    }


    // Prepare JWT with claims set
    private JWTClaimsSet setClaims(User user) {
        return new JWTClaimsSet.Builder()
                .subject(user.getUsername())
                .claim("userID", user.getId())
                .claim("username", user.getUsername())
                .issuer("http://localhost:8080")
                .issueTime(new Date())
                .expirationTime(new Date(new Date().getTime() + 60 * 1000 * 60))
                .build();
    }
}
