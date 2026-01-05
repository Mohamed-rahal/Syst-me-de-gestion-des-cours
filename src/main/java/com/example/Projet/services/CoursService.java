package com.example.Projet.services;

import com.example.Projet.entities.Cours;
import java.util.List;
import java.util.Optional;

public interface CoursService {

    Cours creerCours(Cours cours);

    List<Cours> getAllCours();

    Cours getCoursById(Long id); // <-- Ajout ici

    List<Cours> getCoursParInstructeur(Long instructeurId);

    void supprimerCours(Long id);
    List<Cours> findByInstructeurId(Long instructeurId); // <-- nouvelle méthode

	List<Cours> getCoursPourEtudiantConnecte();

	boolean codeExiste(String code);

}
