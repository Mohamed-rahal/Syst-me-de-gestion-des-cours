package com.example.Projet.repositories;

import com.example.Projet.entities.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CommentaireRepository extends JpaRepository<Commentaire, Long> {
    List<Commentaire> findByAuteurId(Long auteurId);
    List<Commentaire> findByCoursId(Long coursId);
    List<Commentaire> findBySoumissionId(Long soumissionId);
}
