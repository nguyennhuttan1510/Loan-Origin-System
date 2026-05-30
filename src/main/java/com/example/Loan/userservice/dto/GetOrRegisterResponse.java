package com.example.Loan.userservice.dto;

import lombok.*;
import java.util.UUID;

@Data @NoArgsConstructor @AllArgsConstructor
public class GetOrRegisterResponse {
    UUID userCode;
    boolean created;
}
