package com.booster.wallet.boosterwallet.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/passes")
@RequiredArgsConstructor
public class PassController {

    private final ApplePassService applePassService;
    private final GoogleWalletService googleWalletService;
    private final SamsungWalletService samsungWalletService;

    @GetMapping(value = "/apple/{supporterID}", produces = "application/vnd.apple.pkpass")
    public ResponseEntity<byte[]> apple(@PathVariable UUID supporterID) {
        byte[] pkpass = applePassService.buildAndSign(supporterID);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=booster.pkpass")
                .body(pkpass);
    }

    @GetMapping("/google/save/{supporterId}")
    public Map<String, String> googleSave(@PathVariable UUID supporterId) {
        return Map.of("saveUrl", googleService.buildSaveUrl(supporterId));
    }

    @GetMapping("/samsung/add/{supporterId}")
    public Map<String, String> samsungAdd(@PathVariable UUID supporterId) {
        return Map.of("addUrl", samsungService.createOrLinkCard(supporterId));
    }
}
