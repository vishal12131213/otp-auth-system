package model;

import java.time.LocalDateTime;

public class Otp {

    private String otp;
    private LocalDateTime expiryTime;
    private int attempts;

    public Otp(String otp, LocalDateTime expiryTime, int attempts) {
        this.otp = otp;
        this.expiryTime = expiryTime;
        this.attempts = attempts;
    }

    public String getOtp() {
        return otp;
    }

    public LocalDateTime getExpiryTime() {
        return expiryTime;
    }

    public int getAttempts() {
        return attempts;
    }
}
