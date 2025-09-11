package com.booster.wallet.boosterwallet.services;

import java.util.UUID;

public interface ApplePassService { byte[] buildAndSign(UUID supporterId); }