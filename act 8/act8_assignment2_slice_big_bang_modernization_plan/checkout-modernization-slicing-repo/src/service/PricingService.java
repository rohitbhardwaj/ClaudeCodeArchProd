package com.enterprise.checkout.service;

public class PricingService {
    public int price(int subtotalCents) {
        return subtotalCents + (subtotalCents / 10);
    }
}
