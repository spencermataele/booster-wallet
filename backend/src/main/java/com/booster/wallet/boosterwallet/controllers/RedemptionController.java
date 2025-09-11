package com.booster.wallet.boosterwallet.controllers;

import com.booster.wallet.boosterwallet.dto.RedemptionRequest;
import com.booster.wallet.boosterwallet.dto.RedemptionResult;
import com.booster.wallet.boosterwallet.services.RedemptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/redeem")
@RequiredArgsConstructor
public class RedemptionController {

    private final RedemptionService redemptionService;

    @PostMapping("/{offerSlug}")
    public RedemptionResult redeem(@PathVariable String offerSlug,
                                   @RequestBody RedemptionRequest request) {
        return redemptionService.redeem(offerSlug, request);
    }
}
