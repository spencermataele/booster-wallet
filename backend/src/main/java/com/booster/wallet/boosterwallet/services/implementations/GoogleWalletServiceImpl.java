package com.booster.wallet.boosterwallet.services.implementations;

import com.booster.wallet.boosterwallet.services.GoogleWalletService;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class GoogleWalletServiceImpl implements GoogleWalletService {
    @Override public String buildSaveUrl(UUID supporterID) {
        // TODO: build "Save to Google Wallet" URL
        // maybe this: return "https://www.googleapis.com/oauth2/v4/token";
        return "https://example.com/save?sid=" + supporterID;
        // returns dummy data for now
    }
}