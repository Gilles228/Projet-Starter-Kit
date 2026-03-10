package com.example.Notification_service.Controller;

import com.example.Notification_service.Model.Notification;
import com.example.Notification_service.Service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    // GET /api/notifications
    @GetMapping
    public ResponseEntity<List<Notification>> getAll() {
        return ResponseEntity.ok(notificationService.findAll());
    }

    // GET /api/notifications/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Notification> getById(@PathVariable Long id) {
        return notificationService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/notifications/utilisateur/{utilisateurId}
    @GetMapping("/utilisateur/{utilisateurId}")
    public ResponseEntity<List<Notification>> getByUtilisateurId(@PathVariable Long utilisateurId) {
        return ResponseEntity.ok(notificationService.findByUtilisateurId(utilisateurId));
    }

    // GET /api/notifications/statut/{statut}
    @GetMapping("/statut/{statut}")
    public ResponseEntity<List<Notification>> getByStatut(@PathVariable String statut) {
        return ResponseEntity.ok(notificationService.findByStatut(statut));
    }

    // POST /api/notifications
    @PostMapping
    public ResponseEntity<Notification> create(@RequestBody Notification notification) {
        Notification saved = notificationService.save(notification);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // PATCH /api/notifications/{id}/statut
    @PatchMapping("/{id}/statut")
    public ResponseEntity<Notification> updateStatut(@PathVariable Long id,
                                                      @RequestParam String statut) {
        Notification updated = notificationService.updateStatut(id, statut);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/notifications/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        notificationService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}