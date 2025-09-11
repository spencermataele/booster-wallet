package com.booster.wallet.boosterwallet.services;

import org.springframework.http.ResponseEntity;

public interface PasskitWebService {
    ResponseEntity<?> register(
            String deviceId,
            String passTypeId,
            String serial,
            String auth,
            String body
    );
    ResponseEntity<?> unregister(
            String deviceId,
            String passTypeId,
            String serial,
            String auth
    );
    ResponseEntity<byte[]> fetchLatest(
            String passTypeId,
            String serial,
            String auth,
            String since
    );

    void ingestClientLog(String body);
}