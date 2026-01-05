package com.example.Projet.services;

import com.example.Projet.entities.SoumissionEtudiant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public interface SoumissionEtudiantService {

    SoumissionEtudiant creerSoumission(SoumissionEtudiant soumission);

    List<SoumissionEtudiant> getAllSoumissions();

    Optional<SoumissionEtudiant> getSoumissionById(Long id);

    List<SoumissionEtudiant> getSoumissionsParEtudiant(Long etudiantId);

    List<SoumissionEtudiant> getSoumissionsParProjet(Long projetId);

    void noterSoumission(Long soumissionId, Double note, String commentaire);
    List<SoumissionEtudiant> getSoumissionsParCours(Long coursId);

    default Map<Long, List<SoumissionEtudiant>> getSoumissionsParCoursMap(Long coursId) {
        return getSoumissionsParCours(coursId).stream()
                .collect(Collectors.groupingBy(s -> s.getProjet().getId()));
    }
}
