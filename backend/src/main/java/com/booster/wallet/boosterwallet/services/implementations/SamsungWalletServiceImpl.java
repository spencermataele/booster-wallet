package com.booster.wallet.boosterwallet.services.implementations;

import com.booster.wallet.boosterwallet.services.SamsungWalletService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class SamsungWalletServiceImpl implements SamsungWalletService {
    @Override public String createOrLinkCard(UUID supporterID) {
        // TODO: build "Save to Samsung Wallet" URL
        return "https://example.com/save?sid=" + supporterID;
        // returns dummy data for now
    }

    @Override
    public String buildSaveUrl(UUID supporterID) {
        return "";
    }
}
