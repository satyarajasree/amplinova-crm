package com.amplinova.crm.dto.auth;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SetPasswordRequest {
    private String token;
    private String password;
    private String confirmPassword;
}
