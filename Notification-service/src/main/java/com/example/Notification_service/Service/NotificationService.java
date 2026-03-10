package com.example.Notification_service.Service;

import com.example.Notification_service.Model.Notification;
import com.example.Notification_service.Repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public List<Notification> findAll() {
        return notificationRepository.findAll();
    }

    public Optional<Notification> findById(Long id) {
        return notificationRepository.findById(id);
    }

    public List<Notification> findByUtilisateurId(Long utilisateurId) {
        return notificationRepository.findByUtilisateurId(utilisateurId);
    }

    public List<Notification> findByStatut(String statut) {
        return notificationRepository.findByStatut(statut);
    }

    public Notification save(Notification notification) {
        // Validation du type
        if (notification.getType() == null ||
            (!notification.getType().equals("SMS") && !notification.getType().equals("EMAIL"))) {
            throw new RuntimeException("Le type doit être 'SMS' ou 'EMAIL'.");
        }
        // Date de création automatique
        if (notification.getDateCreation() == null) {
            notification.setDateCreation(new Date());
        }
        // Statut par défaut
        if (notification.getStatut() == null || notification.getStatut().isBlank()) {
            notification.setStatut("EN_ATTENTE");
        }
        return notificationRepository.save(notification);
    }

    public Notification updateStatut(Long id, String statut) {
        return notificationRepository.findById(id).map(existing -> {
            existing.setStatut(statut);
            return notificationRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Notification introuvable avec l'id : " + id));
    }

    public void deleteById(Long id) {
        if (!notificationRepository.existsById(id)) {
            throw new RuntimeException("Notification introuvable avec l'id : " + id);
        }
        notificationRepository.deleteById(id);
    }
}