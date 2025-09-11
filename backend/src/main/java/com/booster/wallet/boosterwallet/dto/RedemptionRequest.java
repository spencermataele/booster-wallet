package com.booster.wallet.boosterwallet.dto;

import java.util.UUID;

public record RedemptionRequest(
        UUID supporterId,
        UUID merchantId,
        String nonce,
        String deviceType
) {}
