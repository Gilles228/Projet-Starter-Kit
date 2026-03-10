package com.example.paiement_service.Repository;

import com.example.paiement_service.Model.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PaiementRepository extends JpaRepository<Paiement, Long> {
    List<Paiement> findByReservationId(Long reservationId);
    List<Paiement> findByStatut(String statut);
    Optional<Paiement> findByReferenceTransaction(String referenceTransaction);
}