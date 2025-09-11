package com.booster.wallet.boosterwallet.controllers;

import com.booster.wallet.boosterwallet.services.PasskitWebService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/passkit/v1")
@RequiredArgsConstructor
public class PasskitController {

    private final PasskitWebService passkit;

    @PostMapping("/devices/{deviceLibraryIdentifier}/registrations/{passTypeId}/{serialNumber}")
    public ResponseEntity<?> register(@PathVariable String deviceLibraryIdentifier,
                                      @PathVariable String passTypeId,
                                      @PathVariable String serialNumber,
                                      @RequestHeader("Authorization") String auth,
                                      @RequestBody String body) {
        return passkit.register(deviceLibraryIdentifier, passTypeId, serialNumber, auth, body);
    }

    @DeleteMapping("/devices/{deviceLibraryIdentifier}/registrations/{passTypeId}/{serialNumber}")
    public ResponseEntity<?> unregister(@PathVariable String deviceLibraryIdentifier,
                                        @PathVariable String passTypeId,
                                        @PathVariable String serialNumber,
                                        @RequestHeader("Authorization") String auth) {
        return passkit.unregister(deviceLibraryIdentifier, passTypeId, serialNumber, auth);
    }

    @GetMapping("/passes/{passTypeId}/{serialNumber}")
    public ResponseEntity<byte[]> latest(@PathVariable String passTypeId,
                                         @PathVariable String serialNumber,
                                         @RequestHeader("Authorization") String auth,
                                         @RequestParam(value="updatedSince", required=false) String since) {
        return passkit.fetchLatest(passTypeId, serialNumber, auth, since);
    }

    @PostMapping("/log")
    public ResponseEntity<Void> log(@RequestBody String body) {
        passkit.ingestClientLog(body);
        return ResponseEntity.ok().build();
    }
}
