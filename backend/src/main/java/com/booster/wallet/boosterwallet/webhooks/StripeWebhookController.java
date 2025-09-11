package com.booster.wallet.boosterwallet.webhooks;

import com.booster.wallet.boosterwallet.services.CheckoutService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/webhooks/stripe")
@RequiredArgsConstructor
public class StripeWebhookController {

    private final CheckoutService checkoutService;

    @PostMapping
    public ResponseEntity<Void> handle(@RequestBody String payload,
                                       @RequestHeader("Stripe-Signature") String sig) {
        checkoutService.handleWebhook(payload, sig);
        return ResponseEntity.ok().build();
    }
}
