package com.booster.wallet.boosterwallet.controllers;

import com.booster.wallet.boosterwallet.services.ApplePassService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/passes")
@RequiredArgsConstructor
public class PassController {

    private final ApplePassService applePassService;
    private final com.booster.wallet.boosterwallet.services.GoogleWalletService googleWalletService;
    private final com.booster.wallet.boosterwallet.services.SamsungWalletService samsungWalletService;

    @GetMapping(value = "/apple/{supporterID}", produces = "application/vnd.apple.pkpass")
    public ResponseEntity<byte[]> apple(@PathVariable UUID supporterID) {
        byte[] pkpass = applePassService.buildAndSign(supporterID);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=booster.pkpass")
                .body(pkpass);
    }

    @GetMapping("/google/save/{supporterId}")
    public Map<String, String> googleSave(@PathVariable UUID supporterId) {
        return Map.of("saveUrl", googleWalletService.buildSaveGoogleUrl(supporterId));
    }

    @GetMapping("/samsung/add/{supporterId}")
    public Map<String, String> samsungAdd(@PathVariable UUID supporterId) {
        return Map.of("addUrl", samsungWalletService.createOrLinkCard(supporterId));
    }
}
