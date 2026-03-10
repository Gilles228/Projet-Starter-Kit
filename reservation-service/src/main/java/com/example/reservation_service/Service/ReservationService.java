package com.example.reservation_service.Service;

import com.example.reservation_service.Client.NotificationClient;
import com.example.reservation_service.Client.NotificationRequest;
import com.example.reservation_service.Client.PaiementClient;
import com.example.reservation_service.Client.PaiementRequest;
import com.example.reservation_service.Client.PaiementResponse;
import com.example.reservation_service.Model.Reservation;
import com.example.reservation_service.Repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final TrajetService trajetService;
    private final PaiementClient paiementClient;
    private final NotificationClient notificationClient;

    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    public Optional<Reservation> findById(Long id) {
        return reservationRepository.findById(id);
    }

    public Optional<Reservation> findByReference(String reference) {
        return reservationRepository.findByReference(reference);
    }

    public List<Reservation> findByUtilisateurId(Long utilisateurId) {
        return reservationRepository.findByUtilisateurId(utilisateurId);
    }

    public List<Reservation> findByTrajetId(Long trajetId) {
        return reservationRepository.findByTrajetId(trajetId);
    }

    public List<Reservation> findByStatut(String statut) {
        return reservationRepository.findByStatut(statut);
    }

    public Reservation save(Reservation reservation) {
        if (reservationRepository.existsByTrajetIdAndSiegeNumero(
                reservation.getTrajetId(), reservation.getSiegeNumero())) {
            throw new RuntimeException("Le siège " + reservation.getSiegeNumero()
                    + " est déjà réservé pour ce trajet.");
        }
        if (reservation.getReference() == null || reservation.getReference().isBlank()) {
            reservation.setReference("RES-" + UUID.randomUUID().toString().toUpperCase());
        }
        if (reservation.getDateCreation() == null) {
            reservation.setDateCreation(new Date());
        }
        if (reservation.getStatut() == null || reservation.getStatut().isBlank()) {
            reservation.setStatut("EN_ATTENTE");
        }
        return reservationRepository.save(reservation);
    }

    // ✅ MÉTHODE AJOUTÉE — Communication inter-services
    public Reservation reserverAvecPaiement(Reservation reservation, String moyenPaiement) {

        // ÉTAPE 1 — Vérifier que le siège est disponible
        if (reservationRepository.existsByTrajetIdAndSiegeNumero(
                reservation.getTrajetId(), reservation.getSiegeNumero())) {
            throw new RuntimeException("Le siège " + reservation.getSiegeNumero()
                    + " est déjà réservé pour ce trajet.");
        }

        // ÉTAPE 2 — Récupérer le prix du trajet
        var trajet = trajetService.findById(reservation.getTrajetId())
                .orElseThrow(() -> new RuntimeException("Trajet introuvable."));

        // ÉTAPE 3 — Sauvegarder la réservation EN_ATTENTE
        reservation.setReference("RES-" + UUID.randomUUID().toString().toUpperCase());
        reservation.setDateCreation(new Date());
        reservation.setStatut("EN_ATTENTE");
        Reservation saved = reservationRepository.save(reservation);

        try {
            // ÉTAPE 4 — Appel paiement-service
            PaiementResponse paiement = paiementClient.creerPaiement(
                new PaiementRequest(saved.getId(), trajet.getPrix(), moyenPaiement)
            );

            // ÉTAPE 5 — Mettre à jour le statut selon résultat paiement
            if ("EN_ATTENTE".equals(paiement.getStatut())
                    || "VALIDE".equals(paiement.getStatut())) {
                saved.setStatut("CONFIRMEE");
            } else {
                saved.setStatut("ANNULEE");
            }
            reservationRepository.save(saved);

            // ÉTAPE 6 — Envoyer notification
            notificationClient.envoyerNotification(new NotificationRequest(
                saved.getUtilisateurId(),
                "EMAIL",
                "Votre réservation " + saved.getReference()
                    + " est confirmée. Référence paiement : "
                    + paiement.getReferenceTransaction()
            ));

        } catch (Exception e) {
            log.error("Erreur inter-services : {}", e.getMessage());
            saved.setStatut("ANNULEE");
            reservationRepository.save(saved);
            throw new RuntimeException("Réservation annulée : " + e.getMessage());
        }

        return saved;
    }

    public Reservation updateStatut(Long id, String statut) {
        return reservationRepository.findById(id).map(existing -> {
            existing.setStatut(statut);
            return reservationRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Réservation introuvable avec l'id : " + id));
    }

    public void deleteById(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new RuntimeException("Réservation introuvable avec l'id : " + id);
        }
        reservationRepository.deleteById(id);
    }
}