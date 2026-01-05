package com.example.Projet.repositories;


import com.example.Projet.entities.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SoumissionEtudiantRepository extends JpaRepository<SoumissionEtudiant, Long> {
    List<SoumissionEtudiant> findByEtudiantId(Long etudiantId);
    List<SoumissionEtudiant> findByProjetId(Long projetId);
    // Récupère toutes les soumissions pour tous les projets d’un cours
    @Query("SELECT s FROM SoumissionEtudiant s WHERE s.projet.cours.id = :coursId")
    List<SoumissionEtudiant> findAllByCoursId(@Param("coursId") Long coursId);
    @Query("""
            SELECT s
            FROM SoumissionEtudiant s
            WHERE s.projet.cours.id = :coursId
        """)
    List<SoumissionEtudiant> getSoumissionsParCours(Long coursId);
    // Récupérer toutes les soumissions dont le projet appartient à un cours donné
    List<SoumissionEtudiant> findByProjet_Cours_Id(Long coursId);
}


