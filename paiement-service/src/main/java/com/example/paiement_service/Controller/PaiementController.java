package com.example.paiement_service.Controller;

import com.example.paiement_service.Model.Paiement;
import com.example.paiement_service.Service.PaiementService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paiements")
@RequiredArgsConstructor
public class PaiementController {

    private final PaiementService paiementService;

    // GET /api/paiements
    @GetMapping
    public ResponseEntity<List<Paiement>> getAll() {
        return ResponseEntity.ok(paiementService.findAll());
    }

    // GET /api/paiements/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Paiement> getById(@PathVariable Long id) {
        return paiementService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/paiements/reservation/{reservationId}
    @GetMapping("/reservation/{reservationId}")
    public ResponseEntity<List<Paiement>> getByReservationId(@PathVariable Long reservationId) {
        return ResponseEntity.ok(paiementService.findByReservationId(reservationId));
    }

    // GET /api/paiements/statut/{statut}
    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<Paiement>> getByStatut(@PathVariable String statut) {
        return ResponseEntity.ok(paiementService.findByStatut(statut));
    }

    // GET /api/paiements/reference/{ref}
    @GetMapping("/reference/{ref}")
    public ResponseEntity<Paiement> getByReference(@PathVariable String ref) {
        return paiementService.findByReferenceTransaction(ref)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/paiements
    @PostMapping
    public ResponseEntity<Paiement> create(@RequestBody Paiement paiement) {
        Paiement saved = paiementService.save(paiement);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PATCH /api/paiements/{id}/statut
    @PatchMapping("/{id}/statut")
    public ResponseEntity<Paiement> updateStatut(@PathVariable Long id,
                                                  @RequestParam String statut) {
        Paiement updated = paiementService.updateStatut(id, statut);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/paiements/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        paiementService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}