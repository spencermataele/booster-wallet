package com.booster.wallet.boosterwallet.services;

import java.util.UUID;

public interface GoogleWalletService { String buildSaveUrl(UUID supporterId);

    String buildSaveGoogleUrl(UUID supporterId);
}