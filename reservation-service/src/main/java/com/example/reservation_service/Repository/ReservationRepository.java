package com.example.reservation_service.Repository;

import com.example.reservation_service.Model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByUtilisateurId(Long utilisateurId);
    List<Reservation> findByTrajetId(Long trajetId);
    List<Reservation> findByStatut(String statut);
    Optional<Reservation> findByReference(String reference);
    boolean existsByTrajetIdAndSiegeNumero(Long trajetId, Integer siegeNumero);
}