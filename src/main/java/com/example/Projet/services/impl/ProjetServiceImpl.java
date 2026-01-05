package com.example.Projet.services.impl;

import com.example.Projet.entities.Projet;
import com.example.Projet.repositories.ProjetRepository;
import com.example.Projet.services.ProjetService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjetServiceImpl implements ProjetService {

    private final ProjetRepository projetRepository;

    public ProjetServiceImpl(ProjetRepository projetRepository) {
        this.projetRepository = projetRepository;
    }

    @Override
    public Projet creerProjet(Projet projet) {
        return projetRepository.save(projet);
    }

    @Override
    public List<Projet> getAllProjets() {
        return projetRepository.findAll();
    }

    @Override
    public Optional<Projet> getProjetById(Long id) {
        return projetRepository.findById(id);
    }

    @Override
    public List<Projet> getProjetsParCours(Long coursId) {
        return projetRepository.findByCoursId(coursId);
    }

}
