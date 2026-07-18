package com.placement.portal.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class VerifiedEmailService {

    private static final Logger logger = LoggerFactory.getLogger(VerifiedEmailService.class);

    private final ConcurrentHashMap<String, Instant> verified = new ConcurrentHashMap<>();
    private final Duration ttl;

    public VerifiedEmailService(@Value("${auth.otp-verified-ttl-minutes:10}") long ttlMinutes) {
        this.ttl = Duration.ofMinutes(ttlMinutes);
    }

    public void markVerified(String email) {
        if (email == null || email.trim().isEmpty()) return;
        Instant expires = Instant.now().plus(ttl);
        verified.put(email, expires);
        logger.info("Marked email {} as verified until {}", email, expires);
    }

    public boolean isVerified(String email) {
        if (email == null) return false;
        Instant exp = verified.get(email);
        if (exp == null) return false;
        if (exp.isBefore(Instant.now())) {
            verified.remove(email);
            return false;
        }
        return true;
    }

    public void clear(String email) {
        verified.remove(email);
    }
}
