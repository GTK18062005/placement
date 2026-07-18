package com.placement.portal.controller;

import com.placement.portal.dto.request.LoginRequest;
import com.placement.portal.dto.request.RegisterRequest;
import com.placement.portal.dto.response.AuthResponse;
import com.placement.portal.service.AuthService;
import com.placement.portal.service.OtpService;
import com.placement.portal.service.VerifiedEmailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    private final AuthService authService;
    private final OtpService otpService;
    private final VerifiedEmailService verifiedEmailService;

    @Value("${auth.require-otp:true}")
    private boolean requireOtp;

    @PostMapping("/send-otp")
    public ResponseEntity<?> sendOtp(@RequestBody Map<String, String> body) {
        try {
            String email = body.get("email");
            String name = body.getOrDefault("name", "");
            otpService.sendOtp(email, name);
            Map<String, Object> resp = new HashMap<>();
            resp.put("success", true);
            resp.put("message", "OTP sent (dev-mode). Check application logs for the code.");
            return ResponseEntity.ok(resp);
        } catch (IllegalArgumentException e) {
            logger.warn("sendOtp bad request: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", e.getMessage()));
        } catch (Exception e) {
            logger.error("sendOtp error", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("success", false, "message", e.getMessage()));
        }
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<?> verifyOtp(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String otp = body.get("otp");
        if (email == null || otp == null) {
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", "email and otp are required"));
        }
        boolean ok = otpService.verifyOtp(email, otp);
        if (ok) {
            verifiedEmailService.markVerified(email);
            return ResponseEntity.ok(Map.of("success", true, "message", "OTP verified"));
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("success", false, "message", "Invalid or expired OTP"));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(
            @Valid @RequestBody RegisterRequest request
    ) {
        try {
            if (requireOtp) {
                String email = request.getEmail();
                String otp = request.getOtp();
                boolean verified = false;
                if (otp != null && !otp.trim().isEmpty()) {
                    verified = otpService.verifyOtp(email, otp);
                    if (verified) {
                        // mark transient verified state
                        verifiedEmailService.markVerified(email);
                    }
                } else {
                    verified = verifiedEmailService.isVerified(email);
                }
                if (!verified) {
                    logger.warn("Attempt to register without valid OTP for {}", request.getEmail());
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("success", false, "message", "OTP verification required"));
                }
            }
            return ResponseEntity.ok(authService.register(request));
        } catch (IllegalArgumentException e) {
            logger.warn("register bad request: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", e.getMessage()));
        } catch (RuntimeException e) {
            logger.error("register runtime error", e);
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("success", false, "message", e.getMessage()));
        } catch (Exception e) {
            logger.error("register unexpected error", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("success", false, "message", "Internal server error"));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @Valid @RequestBody LoginRequest request
    ) {
        try {
            return ResponseEntity.ok(authService.login(request));
        } catch (IllegalArgumentException e) {
            logger.warn("login bad request: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("success", false, "message", e.getMessage()));
        } catch (RuntimeException e) {
            logger.error("login failed", e);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("success", false, "message", e.getMessage()));
        }
    }
}
