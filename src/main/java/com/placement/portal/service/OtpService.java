package com.placement.portal.service;

import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OtpService {

    private static final Duration OTP_TTL = Duration.ofMinutes(5);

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

    /**
     * Send OTP in dev-mode: store OTP in-memory and log it. In production this should send an email/SMS.
     */
    public void sendOtp(String email, String name) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required");
        }
        String code = String.format("%06d", random.nextInt(1_000_000));
        Instant expires = Instant.now().plus(OTP_TTL);
        store.put(email, new OtpEntry(code, expires));

        // Dev-mode behavior: log OTP instead of sending
        System.out.println("[DEV-OTP] OTP for " + email + " is: " + code + " (expires in " + OTP_TTL.toMinutes() + " minutes)");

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
