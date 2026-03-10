package com.example.reservation_service.Client;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PaiementResponse {
    private Long id;
    private String statut;
    private String referenceTransaction;
}