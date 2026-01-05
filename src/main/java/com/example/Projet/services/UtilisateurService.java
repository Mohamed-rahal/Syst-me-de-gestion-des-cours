package com.example.Projet.services;

import com.example.Projet.entities.RoleUtilisateur;
import com.example.Projet.entities.Utilisateur;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UtilisateurService {

    Utilisateur creerUtilisateur(Utilisateur utilisateur);
    void updateUtilisateur(Utilisateur utilisateur); // Ajout

    
    
    List<Utilisateur> getAllUtilisateurs();

    Optional<Utilisateur> getUtilisateurById(Long id);

    Optional<Utilisateur> getUtilisateurByEmail(String email);

    void supprimerUtilisateur(Long id);
    List<Utilisateur> getAllInstructeurs();

	List<Utilisateur> getEtudiantsByCoursId(Long id);
	  List<Utilisateur> getAllEtudiants();
	// Dans UtilisateurRepository
	  @Query("SELECT u FROM Utilisateur u WHERE u.role = :role")
	  List<Utilisateur> findByRole(@Param("role") RoleUtilisateur role);
	    List<Utilisateur> getUtilisateursByRole(RoleUtilisateur role);
		boolean emailExiste(String email);


}
