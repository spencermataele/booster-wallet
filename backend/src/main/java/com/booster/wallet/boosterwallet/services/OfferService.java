package com.booster.wallet.boosterwallet.services;

import com.booster.wallet.boosterwallet.dto.OfferDto;
import java.util.*;

public interface OfferService {
    List<OfferDto> getPublicOffers();
    List<OfferDto> getOffersForSupporter(UUID supporterId);
}