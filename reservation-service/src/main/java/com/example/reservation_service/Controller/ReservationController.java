package com.example.reservation_service.Controller;

import com.example.reservation_service.Model.Reservation;
import com.example.reservation_service.Service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @GetMapping
    public ResponseEntity<List<Reservation>> getAll() {
        return ResponseEntity.ok(reservationService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getById(@PathVariable Long id) {
        return reservationService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/reference/{reference}")
    public ResponseEntity<Reservation> getByReference(@PathVariable String reference) {
        return reservationService.findByReference(reference)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/utilisateur/{utilisateurId}")
    public ResponseEntity<List<Reservation>> getByUtilisateur(@PathVariable Long utilisateurId) {
        return ResponseEntity.ok(reservationService.findByUtilisateurId(utilisateurId));
    }

    @GetMapping("/trajet/{trajetId}")
    public ResponseEntity<List<Reservation>> getByTrajet(@PathVariable Long trajetId) {
        return ResponseEntity.ok(reservationService.findByTrajetId(trajetId));
    }

    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<Reservation>> getByStatut(@PathVariable String statut) {
        return ResponseEntity.ok(reservationService.findByStatut(statut));
    }

    // ✅ Création simple sans paiement
    @PostMapping
    public ResponseEntity<Reservation> create(@RequestBody Reservation reservation) {
        Reservation saved = reservationService.save(reservation);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // ✅ CE ENDPOINT ÉTAIT MANQUANT — Réservation avec paiement inter-services
    @PostMapping("/reserver")
    public ResponseEntity<Reservation> reserver(
            @RequestBody Reservation reservation,
            @RequestParam String moyenPaiement) {
        Reservation saved = reservationService.reserverAvecPaiement(reservation, moyenPaiement);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PatchMapping("/{id}/statut")
    public ResponseEntity<Reservation> updateStatut(@PathVariable Long id,
                                                     @RequestParam String statut) {
        Reservation updated = reservationService.updateStatut(id, statut);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        reservationService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}