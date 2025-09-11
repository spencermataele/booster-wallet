package com.booster.wallet.booserwallet.services;

public interface CheckoutService { void handleWebhook(String payload, String signature); }