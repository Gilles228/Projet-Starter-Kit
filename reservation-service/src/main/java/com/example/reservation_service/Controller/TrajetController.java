package com.example.reservation_service.Controller;

import com.example.reservation_service.Model.Trajet;
import com.example.reservation_service.Service.TrajetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trajets")
@RequiredArgsConstructor
public class TrajetController {

    private final TrajetService trajetService;

    // GET /api/trajets
    @GetMapping
    public ResponseEntity<List<Trajet>> getAll() {
        return ResponseEntity.ok(trajetService.findAll());
    }

    // GET /api/trajets/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Trajet> getById(@PathVariable Long id) {
        return trajetService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/trajets/disponibles
    @GetMapping("/disponibles")
    public ResponseEntity<List<Trajet>> getDisponibles() {
        return ResponseEntity.ok(trajetService.findTrajetsDisponibles());
    }

    // GET /api/trajets/recherche?depart=Paris&arrivee=Lyon
    @GetMapping("/recherche")
    public ResponseEntity<List<Trajet>> recherche(
            @RequestParam(required = false) String depart,
            @RequestParam(required = false) String arrivee) {

        if (depart != null && arrivee != null) {
            return ResponseEntity.ok(trajetService.findByDepartAndArrivee(depart, arrivee));
        } else if (depart != null) {
            return ResponseEntity.ok(trajetService.findByDepart(depart));
        } else if (arrivee != null) {
            return ResponseEntity.ok(trajetService.findByArrivee(arrivee));
        }
        return ResponseEntity.ok(trajetService.findAll());
    }

    // GET /api/trajets/prix?max=5000
    @GetMapping("/prix")
    public ResponseEntity<List<Trajet>> getByPrixMax(@RequestParam Integer max) {
        return ResponseEntity.ok(trajetService.findByPrixMax(max));
    }

    // POST /api/trajets
    @PostMapping
    public ResponseEntity<Trajet> create(@RequestBody Trajet trajet) {
        Trajet saved = trajetService.save(trajet);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PUT /api/trajets/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Trajet> update(@PathVariable Long id,
                                          @RequestBody Trajet trajet) {
        Trajet updated = trajetService.update(id, trajet);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/trajets/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        trajetService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}