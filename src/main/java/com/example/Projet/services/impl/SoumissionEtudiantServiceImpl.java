package com.example.Projet.services.impl;

import com.example.Projet.entities.SoumissionEtudiant;
import com.example.Projet.repositories.SoumissionEtudiantRepository;
import com.example.Projet.services.SoumissionEtudiantService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SoumissionEtudiantServiceImpl implements SoumissionEtudiantService {

    private final SoumissionEtudiantRepository soumissionRepository;
    private final SoumissionEtudiantRepository soumissionRepo; // <-- ici

    public SoumissionEtudiantServiceImpl(SoumissionEtudiantRepository soumissionRepository,SoumissionEtudiantRepository soumissionRepo) {
        this.soumissionRepository = soumissionRepository;
        this.soumissionRepo = soumissionRepo; // injection

    }

    @Override
    public SoumissionEtudiant creerSoumission(SoumissionEtudiant soumission) {
        return soumissionRepository.save(soumission);
    }

    @Override
    public List<SoumissionEtudiant> getAllSoumissions() {
        return soumissionRepository.findAll();
    }

    @Override
    public List<SoumissionEtudiant> getSoumissionsParCours(Long coursId) {
        return soumissionRepo.findByProjet_Cours_Id(coursId);
    }

    @Override
    public Optional<SoumissionEtudiant> getSoumissionById(Long id) {
        return soumissionRepository.findById(id);
    }

    @Override
    public List<SoumissionEtudiant> getSoumissionsParEtudiant(Long etudiantId) {
        return soumissionRepository.findByEtudiantId(etudiantId);
    }

    @Override
    public List<SoumissionEtudiant> getSoumissionsParProjet(Long projetId) {
        return soumissionRepository.findByProjetId(projetId);
    }

    @Override
    public void noterSoumission(Long soumissionId, Double note, String commentaire) {
        SoumissionEtudiant s = soumissionRepository.findById(soumissionId).orElseThrow();
        s.setNote(note);
        s.setCommentairesInstructeur(commentaire);
        soumissionRepository.save(s);
    }
}
