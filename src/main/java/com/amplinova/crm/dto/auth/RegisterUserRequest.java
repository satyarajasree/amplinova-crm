package com.amplinova.crm.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterUserRequest {

    @NotBlank(message = "Full name is required")
    private String fullName;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    private String username;

    private String profileImage;

    private String gender;

    private String assignedMobileNumber;

    private String address;

    @NotNull(message = "Role ID is required")
    private Long roleId;

    private Long assignedUnderId;
}

