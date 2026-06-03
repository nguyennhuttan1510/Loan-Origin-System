package com.example.Loan.userservice.client;

import com.example.Loan.userservice.dto.BorrowerInfoResponse;
import com.example.Loan.userservice.dto.GetOrRegisterRequest;
import com.example.Loan.userservice.dto.GetOrRegisterResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserServiceClient {

    @Qualifier("userServiceRestClient")
    private final RestClient userServiceRestClient;

    public GetOrRegisterResponse getOrRegister(GetOrRegisterRequest request) {
        Map<String, Object> response = userServiceRestClient.post()
            .uri("/internal/v1/users/get-or-register")
            .body(request)
            .retrieve()
            .body(new ParameterizedTypeReference<>() {});
        return extractGetOrRegister(response);
    }

    public List<Map<String, Object>> getStaff(String department) {
        String uri = department != null
            ? "/internal/v1/users/staff?department=" + department
            : "/internal/v1/users/staff";
        return userServiceRestClient.get().uri(uri).retrieve()
            .body(new ParameterizedTypeReference<>() {});
    }

    public Map<String, Object> updateUser(UUID userCode, Map<String, Object> payload) {
        return userServiceRestClient.put()
            .uri("/internal/v1/users/{userCode}", userCode)
            .body(payload)
            .retrieve()
            .body(new ParameterizedTypeReference<>() {});
    }

    public BorrowerInfoResponse getByCode(UUID userCode) {
        if (userCode == null) return null;
        try {
            Map<String, Object> response = userServiceRestClient.get()
                .uri("/internal/v1/users/{userCode}", userCode)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
            return extractBorrowerInfo(response);
        } catch (Exception e) {
            log.warn("Failed to fetch user {} from user-service: {}", userCode, e.getMessage());
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    private BorrowerInfoResponse extractBorrowerInfo(Map<String, Object> response) {
        if (response == null) return null;
        Object data = response.get("data");
        if (!(data instanceof Map<?, ?> map)) return null;
        return BorrowerInfoResponse.builder()
            .userCode(map.get("userCode") != null ? map.get("userCode").toString() : null)
            .username(map.get("username") != null ? map.get("username").toString() : null)
            .email(map.get("email") != null ? map.get("email").toString() : null)
            .fullName(map.get("fullName") != null ? map.get("fullName").toString() : null)
            .phoneNumber(map.get("phoneNumber") != null ? map.get("phoneNumber").toString() : null)
            .nationalId(map.get("nationalId") != null ? map.get("nationalId").toString() : null)
            .national(map.get("national") != null ? map.get("national").toString() : null)
            .userType(map.get("userType") != null ? map.get("userType").toString() : null)
            .active(Boolean.TRUE.equals(map.get("active")))
            .build();
    }

    @SuppressWarnings("unchecked")
    private GetOrRegisterResponse extractGetOrRegister(Map<String, Object> response) {
        if (response == null) return null;
        Object data = response.get("data");
        if (data instanceof Map<?, ?> map) {
            GetOrRegisterResponse r = new GetOrRegisterResponse();
            Object code = map.get("userCode");
            if (code != null) r.setUserCode(UUID.fromString(code.toString()));
            r.setCreated(Boolean.TRUE.equals(map.get("created")));
            return r;
        }
        return null;
    }
}
