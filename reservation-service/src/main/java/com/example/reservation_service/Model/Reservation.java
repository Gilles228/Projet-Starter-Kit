package com.example.reservation_service.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Table(name = "Reservation")
@Entity
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column()
    private String reference;

    @Column()
    private Long utilisateurId;

    @Column()
    private Long trajetId;

    @Column()
    private Integer siegeNumero;

    @Column()
    private String statut; 

    @Column()
    private Date dateCreation;

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Reservation other = (Reservation) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Reservation [id=" + id + ", reference=" + reference + ", utilisateurId=" + utilisateurId
                + ", trajetId=" + trajetId + ", siegeNumero=" + siegeNumero + ", statut=" + statut
                + ", dateCreation=" + dateCreation + "]";
    }

}