package com.example.Projet.services;

import com.example.Projet.entities.Projet;
import java.util.List;
import java.util.Optional;

public interface ProjetService {

    Projet creerProjet(Projet projet);

    List<Projet> getAllProjets();

    List<Projet> getProjetsParCours(Long coursId);

    Optional<Projet> getProjetById(Long id);
}