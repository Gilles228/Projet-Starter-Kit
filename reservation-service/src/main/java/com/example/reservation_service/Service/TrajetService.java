package com.example.reservation_service.Service;

import com.example.reservation_service.Model.Trajet;
import com.example.reservation_service.Repository.TrajetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TrajetService {

    private final TrajetRepository trajetRepository;

    public List<Trajet> findAll() {
        return trajetRepository.findAll();
    }

    public Optional<Trajet> findById(Long id) {
        return trajetRepository.findById(id);
    }

    public List<Trajet> findByDepart(String depart) {
        return trajetRepository.findByDepart(depart);
    }

    public List<Trajet> findByArrivee(String arrivee) {
        return trajetRepository.findByArrivee(arrivee);
    }

    public List<Trajet> findByDepartAndArrivee(String depart, String arrivee) {
        return trajetRepository.findByDepartAndArrivee(depart, arrivee);
    }

    public List<Trajet> findTrajetsDisponibles() {
        // Retourne les trajets dont l'heure de départ est dans le futur
        return trajetRepository.findByHeureDepartAfter(new Date());
    }

    public List<Trajet> findByPrixMax(Integer prixMax) {
        return trajetRepository.findByPrixLessThanEqual(prixMax);
    }

    public Trajet save(Trajet trajet) {
        // Validation des champs obligatoires
        if (trajet.getDepart() == null || trajet.getDepart().isBlank()) {
            throw new RuntimeException("Le lieu de départ est obligatoire.");
        }
        if (trajet.getArrivee() == null || trajet.getArrivee().isBlank()) {
            throw new RuntimeException("Le lieu d'arrivée est obligatoire.");
        }
        if (trajet.getDepart().equalsIgnoreCase(trajet.getArrivee())) {
            throw new RuntimeException("Le départ et l'arrivée ne peuvent pas être identiques.");
        }
        if (trajet.getHeureDepart() == null || trajet.getHeureDepart().before(new Date())) {
            throw new RuntimeException("L'heure de départ doit être dans le futur.");
        }
        if (trajet.getPrix() == null || trajet.getPrix() <= 0) {
            throw new RuntimeException("Le prix doit être supérieur à 0.");
        }
        if (trajet.getCapacite() == null || trajet.getCapacite() <= 0) {
            throw new RuntimeException("La capacité doit être supérieure à 0.");
        }
        return trajetRepository.save(trajet);
    }

    public Trajet update(Long id, Trajet updated) {
        return trajetRepository.findById(id).map(existing -> {
            existing.setDepart(updated.getDepart());
            existing.setArrivee(updated.getArrivee());
            existing.setHeureDepart(updated.getHeureDepart());
            existing.setPrix(updated.getPrix());
            existing.setCapacite(updated.getCapacite());
            return trajetRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Trajet introuvable avec l'id : " + id));
    }

    public void deleteById(Long id) {
        if (!trajetRepository.existsById(id)) {
            throw new RuntimeException("Trajet introuvable avec l'id : " + id);
        }
        trajetRepository.deleteById(id);
    }
}