package com.booster.wallet.boosterwallet.services.implementations;

import com.booster.wallet.boosterwallet.services.ApplePassService;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

@Service
public class ApplePassServiceImpl implements ApplePassService {
    @Override
    public byte[] buildAndSign(UUID supporterId) {
        // For now, return a simple dummy payload
        String dummyPass = """
                {
                  "formatVersion": 1,
                  "passTypeIdentifier": "pass.com.example.booster",
                  "serialNumber": "%s",
                  "teamIdentifier": "TEAMID1234",
                  "organizationName": "Panthers Basketball",
                  "description": "Placeholder pass until signing is implemented"
                }
                """.formatted(supporterId);

        // Wrap in a fake .pkpass (right now just bytes — enough for testing endpoint)
        return dummyPass.getBytes(StandardCharsets.UTF_8);
    }
}