package com.amplinova.crm.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {

    private String message;       // Success message (Login/Register/Refresh)
    private Long userId;          // Logged-In User ID
    private String fullName;      // User full name
    private String email;         // Email
    private String role;          // Assigned Role (ADMIN, MANAGER, SALES)
    private String profileImage;  // Image URL if needed
}

