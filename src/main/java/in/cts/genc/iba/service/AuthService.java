package in.cts.genc.iba.service;

import in.cts.genc.iba.dto.auth.*;
import in.cts.genc.iba.dto.otp.ValidateOtpResponse;
import in.cts.genc.iba.entity.Users;
import in.cts.genc.iba.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final OtpService otpService;

    public LoginResponse login(LoginRequest request) {
        try {
            Users user = userService.getUserByUsername(request.getUsername());

            if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                return LoginResponse.builder()
                        .isSuccess(false)
                        .token(null)
                        .message("Invalid password")
                        .build();
            }

            ValidateOtpResponse otpResp = otpService.validateOtp(request.getValidateOtpRequest());
            if (!otpResp.isValid()) {
                return LoginResponse.builder()
                        .isSuccess(false)
                        .token(null)
                        .message("OTP validation failed: " + otpResp.getMessage())
                        .build();
            }

            String token = jwtService.generateToken(user);

            return LoginResponse.builder()
                    .isSuccess(true)
                    .userId(user.getId())
                    .token(token)
                    .message("Login successful")
                    .build();

        } catch (Exception e) {
            return LoginResponse.builder()
                    .isSuccess(false)
                    .token(null)
                    .message("Login failed: " + e.getMessage())
                    .build();
        }
    }

    public RegisterResponse register(RegisterRequest request) {
        try {
            ValidateOtpResponse otpResp = otpService.validateOtp(request.getValidateOtpRequest());
            if (!otpResp.isValid()) {
                return RegisterResponse.builder()
                        .isSuccess(false)
                        .userId(null)
                        .message("OTP validation failed: " + otpResp.getMessage())
                        .build();
            }

            Users user = Users.builder()
                    .id(UUID.randomUUID().toString())
                    .username(request.getUsername())
                    .password(passwordEncoder.encode(request.getPassword()))
                    .email(request.getEmail())
                    .mobile(request.getMobile())
                    .build();

            Users savedUser = userService.registerUser(user);

            return RegisterResponse.builder()
                    .userId(savedUser.getId())
                    .isSuccess(true)
                    .message("User registered successfully")
                    .build();

        } catch (Exception e) {
            return RegisterResponse.builder()
                    .userId(null)
                    .isSuccess(false)
                    .message("Registration failed: " + e.getMessage())
                    .build();
        }
    }

    public ResetResponse reset(ResetRequest request) {
        try {
            Users user = userService.getUserByEmail(request.getEmail());

            ValidateOtpResponse otpResp = otpService.validateOtp(request.getValidateOtpRequest());
            if (!otpResp.isValid()) {
                return ResetResponse.builder()
                        .isSuccess(false)
                        .message("OTP validation failed: " + otpResp.getMessage())
                        .build();
            }

            user.setPassword(passwordEncoder.encode(request.getNewPassword()));
            userService.updateUser(user.getId(), user);

            return ResetResponse.builder()
                    .isSuccess(true)
                    .message("Password reset successful")
                    .build();

        } catch (Exception e) {
            return ResetResponse.builder()
                    .isSuccess(false)
                    .message("Password reset failed: " + e.getMessage())
                    .build();
        }
    }
}
