package com.booster.wallet.boosterwallet.services;

import java.util.UUID;

public interface SamsungWalletService { String createOrLinkCard(UUID supporterId);

    String buildSaveUrl(UUID supporterID);
}