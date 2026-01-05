package com.example.Projet.services.impl;

import com.example.Projet.entities.RoleUtilisateur;
import com.example.Projet.entities.Utilisateur;
import com.example.Projet.repositories.UtilisateurRepository;
import com.example.Projet.services.UtilisateurService;

import jakarta.transaction.Transactional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UtilisateurServiceImpl implements UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public UtilisateurServiceImpl(UtilisateurRepository utilisateurRepository,PasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;

    }

    @Transactional
    @Override
    public void updateUtilisateur(Utilisateur utilisateur) {
        utilisateurRepository.save(utilisateur);
    }

    @Override
    public Utilisateur creerUtilisateur(Utilisateur utilisateur) {

        // 🔐 1️⃣ Hasher le mot de passe
        String motDePasseHashe = passwordEncoder.encode(utilisateur.getMotDePasse());
        utilisateur.setMotDePasse(motDePasseHashe);

        // 💾 2️⃣ Sauvegarder en base
        return utilisateurRepository.save(utilisateur);
    }

    @Override
    public List<Utilisateur> getAllUtilisateurs() {
        return utilisateurRepository.findAll();
    }
    @Override
    public List<Utilisateur> getEtudiantsByCoursId(Long id) {
        return utilisateurRepository.findEtudiantsByCoursId(id);
    }
    @Override
    public List<Utilisateur> getAllEtudiants() {
        return utilisateurRepository.findByRole(RoleUtilisateur.ETUDIANT);
    }


    @Override
    public Optional<Utilisateur> getUtilisateurById(Long id) {
        return utilisateurRepository.findById(id);
    }
    @Override
    public List<Utilisateur> getAllInstructeurs() {
        return utilisateurRepository.findByRole(RoleUtilisateur.INSTRUCTEUR);
    }


    @Override
    public Optional<Utilisateur> getUtilisateurByEmail(String email) {
        return utilisateurRepository.findByEmail(email);
    }

    @Override
    public void supprimerUtilisateur(Long id) {
        utilisateurRepository.deleteById(id);
    }

	@Override
	public List<Utilisateur> findByRole(RoleUtilisateur role) {
		// TODO Auto-generated method stub
		return null;
	}
    
	 @Override
	    public List<Utilisateur> getUtilisateursByRole(RoleUtilisateur role) {
	        return utilisateurRepository.findByRole(role);
	    }
	 public boolean emailExiste(String email) {
		    return utilisateurRepository.findByEmail(email).isPresent();
		}

}
