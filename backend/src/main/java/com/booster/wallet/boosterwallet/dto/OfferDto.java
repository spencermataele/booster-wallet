package com.booster.wallet.boosterwallet.dto;

import java.time.Instant;
import java.util.UUID;

public record OfferDto(
        UUID id,
        String merchantName,
        String title,
        String details,
        boolean singleUse,
        boolean used,
        Instant validFrom,
        Instant validTo
) {}

