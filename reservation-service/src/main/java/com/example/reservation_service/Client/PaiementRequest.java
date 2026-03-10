package com.example.reservation_service.Client;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaiementRequest {
    private Long reservationId;
    private Integer montant;
    private String moyen;
}