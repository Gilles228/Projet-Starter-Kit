package com.example.reservation_service.Repository;

import com.example.reservation_service.Model.Trajet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface TrajetRepository extends JpaRepository<Trajet, Long> {
    List<Trajet> findByDepart(String depart);
    List<Trajet> findByArrivee(String arrivee);
    List<Trajet> findByDepartAndArrivee(String depart, String arrivee);
    List<Trajet> findByHeureDepartAfter(Date date);
    List<Trajet> findByPrixLessThanEqual(Integer prixMax);
}