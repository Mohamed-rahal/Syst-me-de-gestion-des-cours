package com.example.Projet.services;

import com.example.Projet.entities.Commentaire;
import java.util.List;

public interface CommentaireService {

    Commentaire creerCommentaire(Commentaire commentaire);

    List<Commentaire> getAllCommentaires();

    List<Commentaire> getCommentairesParCours(Long coursId);

    List<Commentaire> getCommentairesParSoumission(Long soumissionId);

    void supprimerCommentaire(Long id);
}
