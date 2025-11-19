package com.amplinova.crm.service;

import com.amplinova.crm.dto.*;
import com.amplinova.crm.dto.auth.LoginRequest;
import com.amplinova.crm.dto.auth.LoginResponse;
import com.amplinova.crm.dto.auth.RegisterUserRequest;
import com.amplinova.crm.dto.auth.SetPasswordRequest;

public interface UserService {

    ApiResponse register(RegisterUserRequest request);

    LoginResponse login(LoginRequest request);

    ApiResponse setPassword(SetPasswordRequest request);
}
