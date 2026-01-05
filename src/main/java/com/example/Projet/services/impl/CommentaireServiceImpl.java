package com.example.Projet.services.impl;

import com.example.Projet.entities.Commentaire;
import com.example.Projet.repositories.CommentaireRepository;
import com.example.Projet.services.CommentaireService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentaireServiceImpl implements CommentaireService {

    private final CommentaireRepository commentaireRepository;

    public CommentaireServiceImpl(CommentaireRepository commentaireRepository) {
        this.commentaireRepository = commentaireRepository;
    }

    @Override
    public Commentaire creerCommentaire(Commentaire commentaire) {
        return commentaireRepository.save(commentaire);
    }

    @Override
    public List<Commentaire> getAllCommentaires() {
        return commentaireRepository.findAll();
    }

    @Override
    public List<Commentaire> getCommentairesParCours(Long coursId) {
        return commentaireRepository.findByCoursId(coursId);
    }

    @Override
    public List<Commentaire> getCommentairesParSoumission(Long soumissionId) {
        return commentaireRepository.findBySoumissionId(soumissionId);
    }

    @Override
    public void supprimerCommentaire(Long id) {
        commentaireRepository.deleteById(id);
    }
}
