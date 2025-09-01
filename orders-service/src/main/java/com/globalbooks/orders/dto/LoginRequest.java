
// ===== LoginRequest.java =====
// Location: src/main/java/com/globalbooks/orders/dto/LoginRequest.java
package com.globalbooks.orders.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {

    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Password is required")
    private String password;
}