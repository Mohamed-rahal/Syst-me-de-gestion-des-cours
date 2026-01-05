package com.example.Projet.repositories;


import com.example.Projet.entities.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    Optional<Utilisateur> findByEmail(String email);
    // Nouvelle méthode pour récupérer uniquement les instructeurs
    List<Utilisateur> findByRole(RoleUtilisateur role);
    @Query("SELECT u FROM Utilisateur u JOIN u.cours c WHERE c.id = :id AND u.role = 'ETUDIANT'")
    List<Utilisateur> findEtudiantsByCoursId(Long id);

}
