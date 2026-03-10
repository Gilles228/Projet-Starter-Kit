package com.example.reservation_service.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "paiement-service", url = "${services.paiement.url}")
public interface PaiementClient {

    @PostMapping("/api/paiements")
    PaiementResponse creerPaiement(@RequestBody PaiementRequest request);
}