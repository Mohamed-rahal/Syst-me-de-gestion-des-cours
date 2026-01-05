package com.example.Projet.services.impl;

import com.example.Projet.entities.Cours;
import com.example.Projet.repositories.CoursRepository;
import com.example.Projet.services.CoursService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CoursServiceImpl implements CoursService {

    private final CoursRepository coursRepository;

    public CoursServiceImpl(CoursRepository coursRepository) {
        this.coursRepository = coursRepository;
    }

    @Override
    public Cours creerCours(Cours cours) {
        return coursRepository.save(cours);
    }

    @Override
    public List<Cours> getAllCours() {
        return coursRepository.findAll();
    }
    // Vérifier si un code existe
    public boolean codeExiste(String code) {
        return coursRepository.findByCode(code) != null;
    }

    @Override
    public Cours getCoursById(Long id) {
        return coursRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé avec l'id: " + id));
    }
    @Override
    public List<Cours> findByInstructeurId(Long instructeurId) {
        return coursRepository.findByInstructeurId(instructeurId);
    }

    @Override
    public List<Cours> getCoursParInstructeur(Long instructeurId) {
        return coursRepository.findByInstructeurId(instructeurId);
    }

    @Override
    public void supprimerCours(Long id) {
        coursRepository.deleteById(id);
    }

	@Override
	public List<Cours> getCoursPourEtudiantConnecte() {
		// TODO Auto-generated method stub
		return null;
	}
}
