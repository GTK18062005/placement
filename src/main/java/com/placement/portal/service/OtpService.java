package com.placement.portal.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OtpService {

    private static final Logger logger = LoggerFactory.getLogger(OtpService.class);

    private final Duration otpTtl;

    private static final class OtpEntry {
        final String code;
        final Instant expiresAt;

        OtpEntry(String code, Instant expiresAt) {
            this.code = code;
            this.expiresAt = expiresAt;
        }
    }

    private final ConcurrentHashMap<String, OtpEntry> store = new ConcurrentHashMap<>();
    private final Random random = new Random();

    public OtpService(@Value("${auth.otp-ttl-minutes:5}") long ttlMinutes) {
        this.otpTtl = Duration.ofMinutes(ttlMinutes);
    }

    /**
     * Send OTP in dev-mode: store OTP in-memory and log it. In production this should send an email/SMS.
     */
    public void sendOtp(String email, String name) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        String code = String.format("%06d", random.nextInt(1_000_000));
        Instant expires = Instant.now().plus(otpTtl);
        store.put(email, new OtpEntry(code, expires));

        // Dev-mode behavior: log OTP instead of sending
        logger.info("[DEV-OTP] OTP for {} is: {} (expires in {} minutes)", email, code, otpTtl.toMinutes());

        // In production: integrate with JavaMailSender or other provider here.
    }

    public boolean verifyOtp(String email, String code) {
        if (email == null || code == null) return false;
        OtpEntry entry = store.get(email);
        if (entry == null) return false;
        if (entry.expiresAt.isBefore(Instant.now())) {
            store.remove(email);
            return false;
        }
        boolean ok = entry.code.equals(code);
        if (ok) {
            store.remove(email);
            logger.info("OTP verified for {}", email);
        } else {
            logger.warn("Invalid OTP attempt for {}", email);
        }
        return ok;
    }

    // For debugging / admin purposes
    public Map<String, String> listActiveOtps() {
        return store.entrySet().stream()
                .filter(e -> e.getValue().expiresAt.isAfter(Instant.now()))
                .collect(java.util.stream.Collectors.toMap(Map.Entry::getKey, e -> e.getValue().code));
    }
}
