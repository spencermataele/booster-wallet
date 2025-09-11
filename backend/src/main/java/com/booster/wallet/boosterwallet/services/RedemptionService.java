package com.booster.wallet.boosterwallet.services;

import com.booster.wallet.boosterwallet.dto.*;

public interface RedemptionService {
    RedemptionResult redeem(String offerSlug, RedemptionRequest request);
}
