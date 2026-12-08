package com.acme.coupon.domain;

import java.time.LocalDate;

public class Coupon {
    private final boolean active;
    private final LocalDate expiresOn;
    private final int remainingUses;

    public Coupon(boolean active, LocalDate expiresOn, int remainingUses) {
        this.active = active;
        this.expiresOn = expiresOn;
        this.remainingUses = remainingUses;
    }

    public boolean isActive() {
        return active;
    }

    public LocalDate getExpiresOn() {
        return expiresOn;
    }

    public int getRemainingUses() {
        return remainingUses;
    }
}
