package com.example.paiement_service.Service;

import com.example.paiement_service.Model.Paiement;
import com.example.paiement_service.Repository.PaiementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaiementService {

    private final PaiementRepository paiementRepository;

    // Moyens de paiement acceptés
    private static final List<String> MOYENS_ACCEPTES = List.of("CARTE", "VIREMENT", "ESPECES", "MOBILE_MONEY");

    public List<Paiement> findAll() {
        return paiementRepository.findAll();
    }

    public Optional<Paiement> findById(Long id) {
        return paiementRepository.findById(id);
    }

    public List<Paiement> findByReservationId(Long reservationId) {
        return paiementRepository.findByReservationId(reservationId);
    }

    public List<Paiement> findByStatut(String statut) {
        return paiementRepository.findByStatut(statut);
    }

    public Optional<Paiement> findByReferenceTransaction(String referenceTransaction) {
        return paiementRepository.findByReferenceTransaction(referenceTransaction);
    }

    public Paiement save(Paiement paiement) {
        // Validation du montant
        if (paiement.getMontant() == null || paiement.getMontant() <= 0) {
            throw new RuntimeException("Le montant doit être supérieur à 0.");
        }
        // Validation du moyen de paiement
        if (paiement.getMoyen() == null || !MOYENS_ACCEPTES.contains(paiement.getMoyen())) {
            throw new RuntimeException("Le moyen doit être : " + MOYENS_ACCEPTES);
        }
        // Date de création automatique
        if (paiement.getDateCreation() == null) {
            paiement.setDateCreation(new Date());
        }
        // Statut par défaut
        if (paiement.getStatut() == null || paiement.getStatut().isBlank()) {
            paiement.setStatut("EN_ATTENTE");
        }
        // Génération automatique de la référence de transaction
        if (paiement.getReferenceTransaction() == null || paiement.getReferenceTransaction().isBlank()) {
            paiement.setReferenceTransaction("TXN-" + UUID.randomUUID().toString().toUpperCase());
        }
        return paiementRepository.save(paiement);
    }

    public Paiement updateStatut(Long id, String statut) {
        return paiementRepository.findById(id).map(existing -> {
            existing.setStatut(statut);
            return paiementRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Paiement introuvable avec l'id : " + id));
    }

    public void deleteById(Long id) {
        if (!paiementRepository.existsById(id)) {
            throw new RuntimeException("Paiement introuvable avec l'id : " + id);
        }
        paiementRepository.deleteById(id);
    }
}