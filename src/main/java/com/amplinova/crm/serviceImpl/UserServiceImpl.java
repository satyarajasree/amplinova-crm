package com.amplinova.crm.serviceImpl;

import com.amplinova.crm.auth.JwtService;
import com.amplinova.crm.dto.*;
import com.amplinova.crm.dto.auth.*;
import com.amplinova.crm.entity.PasswordResetToken;
import com.amplinova.crm.entity.Role;
import com.amplinova.crm.entity.User;
import com.amplinova.crm.repository.PasswordResetTokenRepository;
import com.amplinova.crm.repository.RoleRepository;
import com.amplinova.crm.repository.UserRepository;
import com.amplinova.crm.service.EmailService;
import com.amplinova.crm.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final EmailService emailService;
    private final JwtService jwtService;
    private final PasswordResetTokenRepository passwordResetTokenRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(12);

    /** ----------------------------------------------------------
     *  REGISTER NEW USER (NO PASSWORD)
     * ---------------------------------------------------------- */
    @Override
    public ApiResponse register(RegisterUserRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return ApiResponse.error("Email already registered");
        }

        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new RuntimeException("Invalid Role ID"));

        User assignedUnder = null;
        if (request.getAssignedUnderId() != null) {
            assignedUnder = userRepository.findById(request.getAssignedUnderId())
                    .orElseThrow(() -> new RuntimeException("Assigned under user not found"));
        }

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .username(request.getUsername())
                .profileImage(request.getProfileImage())
                .gender(request.getGender())
                .AssignedMobileNumber(request.getAssignedMobileNumber())
                .address(request.getAddress())
                .role(role)
                .assignedUnder(assignedUnder)
                .build();

        User saved = userRepository.save(user);

        // ---------- Generate Password Set Token ----------
        String token = UUID.randomUUID().toString();

        PasswordResetToken resetToken = PasswordResetToken.builder()
                .token(token)
                .expiryDate(new Date(System.currentTimeMillis() + (1000 * 60 * 60))) // 1 hour
                .user(saved)
                .build();

        passwordResetTokenRepository.save(resetToken);

        // ---------- Send Password Set Email ----------
        String link = "http://localhost:3000/set-password?token=" + token;

        emailService.sendEmail(
                saved.getEmail(),
                "Set Your CRM Account Password",
                "Hello " + saved.getFullName() +
                        ",\n\nPlease click the link below to set your password:\n" +
                        link +
                        "\n\nThis link will expire in 1 hour.\n\nRegards,\nCRM Team"
        );

        // ---------- Response ----------
        AuthResponse response = AuthResponse.builder()
                .message("User registered successfully. Password setup link sent to email.")
                .userId(saved.getId())
                .fullName(saved.getFullName())
                .email(saved.getEmail())
                .role(saved.getRole().getName().name())
                .build();

        return ApiResponse.success("Registration successful. A password setup link has been sent to the user’s email.", null);
    }

    /** ----------------------------------------------------------
     *  LOGIN USER
     * ---------------------------------------------------------- */
    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        String accessToken = jwtService.generateToken(user.getEmail(), user.getRole().getName().name());
        String refreshToken = jwtService.generateRefreshToken(user.getEmail(), user.getRole().getName().name());

        // Fetch permissions from role
        List<String> permissions = user.getRole().getPermissions()
                .stream()
                .map(p -> p.getName()) // Get permission name
                .toList();

        return LoginResponse.builder()
                .message("Login successful")
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .role(user.getRole().getName().name())
                .userId(user.getId())
                .permissions(permissions)
                .build();
    }

    /** ----------------------------------------------------------
     *  SET PASSWORD AFTER EMAIL LINK
     * ---------------------------------------------------------- */
    @Override
    public ApiResponse setPassword(SetPasswordRequest request) {

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            return ApiResponse.error("Passwords do not match");
        }

        PasswordResetToken token = passwordResetTokenRepository.findByToken(request.getToken());

        if (token == null || token.getExpiryDate().before(new Date())) {
            return ApiResponse.error("Invalid or expired password setup link");
        }

        User user = token.getUser();

        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);

        passwordResetTokenRepository.delete(token);

        return ApiResponse.success("Password set successfully. You can now login.",null);
    }
}
