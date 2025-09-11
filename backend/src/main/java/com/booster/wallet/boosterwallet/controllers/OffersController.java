package com.booster.wallet.boosterwallet.controllers;

import com.booster.wallet.boosterwallet.dto.OfferDto;
import com.booster.wallet.boosterwallet.services.OfferService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class OffersController {

    private final OfferService offerService;

    @GetMapping("/offers")
    public List<OfferDto> publicOffers() {
        return offerService.getPublicOffers();
    }

    @GetMapping("/supporters/{id}/offers")
    public List<OfferDto> supporterOffers(@PathVariable UUID id) {
        return offerService.getOffersForSupporter(id);
    }
}
