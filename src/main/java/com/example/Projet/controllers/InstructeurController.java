package com.example.Projet.controllers;

import com.example.Projet.entities.Cours;
import com.example.Projet.entities.Projet;
import com.example.Projet.entities.RoleUtilisateur;
import com.example.Projet.entities.Utilisateur;
import com.example.Projet.services.CoursService;
import com.example.Projet.services.ProjetService;
import com.example.Projet.services.SoumissionEtudiantService;
import com.example.Projet.services.UtilisateurService;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.SessionAttribute;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.example.Projet.entities.SoumissionEtudiant;

@Controller
public class InstructeurController {

    private final CoursService coursService;
    private final UtilisateurService utilisateurService;
    private final ProjetService projetService;
    private final SoumissionEtudiantService soumissionEtudiantService;
    private final PasswordEncoder passwordEncoder;

    public InstructeurController(CoursService coursService,
                                 UtilisateurService utilisateurService,
                                 ProjetService projetService,
                                 SoumissionEtudiantService soumissionEtudiantService,
                                 PasswordEncoder passwordEncoder) {
        this.coursService = coursService;
        this.utilisateurService = utilisateurService;
        this.projetService = projetService;
        this.soumissionEtudiantService = soumissionEtudiantService;
        this.passwordEncoder = passwordEncoder;
// injection
    }

    
    @PostMapping("/instructeur/modifier-motdepasse")
    @ResponseBody
    public ResponseEntity<String> modifierMotDePasse(@RequestParam String motDePasse,
                                                     @SessionAttribute("utilisateur") Utilisateur instructeur) {
        // Hasher le mot de passe
        instructeur.setMotDePasse(passwordEncoder.encode(motDePasse));

        // Sauvegarder via le service
        utilisateurService.updateUtilisateur(instructeur);

        return ResponseEntity.ok("Mot de passe modifié");
    }


    @GetMapping("/dashboard_instructeur")
    public String dashboardInstructeur(HttpSession session, Model model) {
        // Récupérer l'instructeur connecté depuis la session
        Utilisateur instructeur = (Utilisateur) session.getAttribute("utilisateur");

        if (instructeur == null || instructeur.getRole() != RoleUtilisateur.INSTRUCTEUR) {
            throw new RuntimeException("Accès refusé : vous devez être connecté en tant qu'instructeur !");
        }

        // Récupérer les cours de cet instructeur
        List<Cours> cours = coursService.findByInstructeurId(instructeur.getId());

        model.addAttribute("cours", cours);
        model.addAttribute("instructeurId", instructeur.getId()); // pour formulaire projet

        return "dashboard_instructeur";
    }


    @GetMapping("/instructeur/projet/new")
    public String formProjet(@RequestParam Long coursId, Model model) {
        Cours cours = coursService.getCoursById(coursId);
        if (cours.getInstructeur().getRole() != RoleUtilisateur.INSTRUCTEUR) {
            throw new RuntimeException("L'instructeur du cours n'a pas le rôle INSTRUCTEUR !");
        }

        Projet projet = new Projet();
        projet.setCours(cours); // Associer le projet au cours
        projet.setInstructeur(cours.getInstructeur()); // Obligatoire pour la contrainte DB
        model.addAttribute("projet", projet);
        return "form-projet";
    }
    @GetMapping("/instructeur/cours/{id}/projets")
    public String projetsEtudiants(@PathVariable Long id, Model model) {

        // Récupérer le cours
        Cours cours = coursService.getCoursById(id);

        // Récupérer tous les projets de ce cours
        List<Projet> projets = projetService.getProjetsParCours(id);

        // Récupérer tous les utilisateurs ETUDIANT
        List<Utilisateur> etudiants = utilisateurService.getAllUtilisateurs()
                                            .stream()
                                            .filter(u -> u.getRole() == RoleUtilisateur.ETUDIANT)
                                            .toList();

        // Construire un map pour retrouver facilement la soumission d'un étudiant pour un projet
        Map<Long, Map<Long, SoumissionEtudiant>> soumissionMap = new HashMap<>();
        for (Projet p : projets) {
            if (p.getSoumissions() != null) {
                for (SoumissionEtudiant s : p.getSoumissions()) {
                    soumissionMap
                        .computeIfAbsent(s.getEtudiant().getId(), k -> new HashMap<>())
                        .put(p.getId(), s);
                }
            }
        }

        model.addAttribute("cours", cours);
        model.addAttribute("projets", projets);
        model.addAttribute("etudiants", etudiants);
        model.addAttribute("soumissionMap", soumissionMap);

        return "projets_etudiants";
    }






    @PostMapping("/instructeur/projet")
    public String saveProjet(@ModelAttribute Projet projet) {
        // Récupérer le cours depuis l'ID transmis
        Cours cours = coursService.getCoursById(projet.getCours().getId());

        // Vérifier que l'instructeur est bien du rôle INSTRUCTEUR
        Utilisateur instructeur = cours.getInstructeur();
        if (instructeur.getRole() != RoleUtilisateur.INSTRUCTEUR) {
            throw new RuntimeException("Seul un instructeur peut lancer un projet !");
        }

        // Associer correctement le projet
        projet.setCours(cours);
        projet.setInstructeur(instructeur);

        // Sauvegarder le projet
        projetService.creerProjet(projet);

        return "redirect:/dashboard_instructeur";}}





