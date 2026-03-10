package com.example.auth_service.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Table( name = "Utilisateur")
@Entity
public class Utilisateur {
@Id 
@GeneratedValue(strategy = GenerationType.UUID)
private String id;

@Column()
private String email;

@Column()
private String motDePasse;

@Column()
private String nomComplet;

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
  Utilisateur other = (Utilisateur) obj;
  if (id == null) {
    if (other.id != null)
      return false;
  } else if (!id.equals(other.id))
    return false;
  return true;
}

@Override
public String toString() {
  return "Utilisateur [id=" + id + ", email=" + email + ", motDePasse=" + motDePasse + ", nomComplet=" + nomComplet
      + "]";
}


}

