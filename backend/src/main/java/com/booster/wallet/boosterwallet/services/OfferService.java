package com.booster.wallet.booserwallet.services;

import com.booster.wallet.dto.*;

public interface RedemptionService {
    RedemptionResult redeem(String offerSlug, RedemptionRequest request);
}