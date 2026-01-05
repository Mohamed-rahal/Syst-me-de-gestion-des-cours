package com.example.Projet.controllers;

import com.example.Projet.entities.Commentaire;
import com.example.Projet.entities.Cours;
import com.example.Projet.entities.Projet;
import com.example.Projet.entities.RoleUtilisateur;
import com.example.Projet.entities.SoumissionEtudiant;
import com.example.Projet.entities.Utilisateur;
import com.example.Projet.services.CommentaireService;
import com.example.Projet.services.CoursService;
import com.example.Projet.services.ProjetService;
import com.example.Projet.services.SoumissionEtudiantService;
import com.example.Projet.services.UtilisateurService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.http.ResponseEntity;
@Controller
public class EtudiantController {

    private final CoursService coursService;
    private final ProjetService projetService;
    private final SoumissionEtudiantService soumissionService;
    private final UtilisateurService utilisateurService;
    private final CommentaireService commentaireService;
    private final PasswordEncoder passwordEncoder;

    public EtudiantController(CoursService coursService,
                              ProjetService projetService,
                              SoumissionEtudiantService soumissionService,
                              UtilisateurService utilisateurService,
                              CommentaireService commentaireService,
                              PasswordEncoder passwordEncoder) {
        this.coursService = coursService;
        this.projetService = projetService;
        this.soumissionService = soumissionService;
        this.utilisateurService = utilisateurService;
        this.commentaireService = commentaireService;
        this.passwordEncoder = passwordEncoder;

    }
    
    @PostMapping("/etudiant/modifier-motdepasse")
    @ResponseBody
    public ResponseEntity<String> modifierMotDePasse(@RequestParam String motDePasse,
                                                     @SessionAttribute("utilisateur") Utilisateur etudiant) {
        // Hasher le mot de passe
        etudiant.setMotDePasse(passwordEncoder.encode(motDePasse));

        // Mettre à jour l'utilisateur
        utilisateurService.updateUtilisateur(etudiant);

        return ResponseEntity.ok("Mot de passe modifié");
    }
    @GetMapping("/mescours")
    public String mesCours(Model model) {
        // Récupérer les cours de l'étudiant connecté
        List<Cours> cours = coursService.getCoursPourEtudiantConnecte();

        // Filtrer les projets dont la date limite n'est pas passée
        for (Cours c : cours) {
            List<Projet> projetsValides = c.getProjets().stream()
                .filter(p -> !p.getDateLimite().isBefore(LocalDate.now()))
                .collect(Collectors.toList());
            c.setProjets(projetsValides);
        }

        model.addAttribute("cours", cours);
        return "mes_cours"; // nom du template Thymeleaf
    }


    @GetMapping("/projets/{id}/soumettre")
    public String formSoumission(@PathVariable Long id, HttpSession session, Model model) {
        // Récupérer le projet
        Projet projet = projetService.getProjetById(id)
                .orElseThrow(() -> new RuntimeException("Projet non trouvé"));

        // Récupérer l'étudiant connecté depuis la session
        Utilisateur etudiant = (Utilisateur) session.getAttribute("utilisateur");
        if (etudiant == null) {
            throw new RuntimeException("Étudiant non trouvé");
        }

        model.addAttribute("projet", projet);
        model.addAttribute("etudiant", etudiant);
        return "form-soumission";
    }


    @GetMapping("/cours/{id}/commentaires")
    public String listeCommentaires(@PathVariable Long id, Model model) {
        Cours cours = coursService.getCoursById(id);
        List<Commentaire> commentaires = commentaireService.getCommentairesParCours(id);

        model.addAttribute("cours", cours);
        model.addAttribute("commentaires", commentaires);
        model.addAttribute("nouveauCommentaire", new Commentaire());

        return "commentaires_cours"; // correspond exactement au template
    }


    @GetMapping("/dashboard_etudiant")
    public String dashboardEtudiant(HttpSession session, Model model) {
        // Récupérer l'étudiant connecté depuis la session
        Utilisateur etudiant = (Utilisateur) session.getAttribute("utilisateur");
        model.addAttribute("etudiant", etudiant);

        // Récupérer le nombre total de cours depuis la base
        long totalCours = coursService.getAllCours().size();
        model.addAttribute("totalCours", totalCours);
     // Nombre total de projets
        long totalProjet = projetService.getAllProjets().size();
        model.addAttribute("totalProjet", totalProjet);
        // Récupérer le nombre total d'étudiants depuis la base
        long totalEtudiants = utilisateurService.getAllUtilisateurs().stream()
                .filter(u -> u.getRole() == RoleUtilisateur.ETUDIANT)
                .count();
        model.addAttribute("totalEtudiants", totalEtudiants);

        return "dashboard_etudiant";
    }


    @GetMapping("/cours")
    public String listeCours(Model model) {
        List<Cours> cours = coursService.getAllCours();
        model.addAttribute("cours", cours);
        return "cours_etudiant";
    }

  

    @GetMapping("/cours/{id}/projets")
    public String voirProjets(@PathVariable Long id, Model model) {
        List<Projet> projets = projetService.getProjetsParCours(id);
        model.addAttribute("projets", projets);
        return "etudiant/projets";
    }
    @PostMapping("/projets/{id}/soumettre")
    public String soumettreProjet(@PathVariable Long id,
                                  @RequestParam String fichierUrl,
                                  HttpSession session) {

        // Récupérer l'étudiant connecté depuis la session
        Utilisateur utilisateur = (Utilisateur) session.getAttribute("utilisateur");
        if (utilisateur == null) {
            throw new RuntimeException("Utilisateur non trouvé");
        }

        // Récupérer le projet
        Projet projet = projetService.getProjetById(id)
                .orElseThrow(() -> new RuntimeException("Projet non trouvé"));

        // Créer la soumission
        SoumissionEtudiant soumission = new SoumissionEtudiant();
        soumission.setEtudiant(utilisateur); // Étudiant connecté
        soumission.setProjet(projet);
        soumission.setFichierUrl(fichierUrl);
        soumission.setDateSoumission(LocalDateTime.now());

        soumissionService.creerSoumission(soumission);

        return "redirect:/cours"; // ou "/mescours" selon ton besoin
    }



    @PostMapping("/cours/{id}/commentaire")
    public String ajouterCommentaire(@PathVariable Long id,
                                     @RequestParam String texte,
                                     @SessionAttribute("utilisateur") Utilisateur etudiant) {
        Cours cours = coursService.getCoursById(id);

        Commentaire commentaire = new Commentaire();
        commentaire.setCours(cours);
        commentaire.setAuteur(etudiant);
        commentaire.setTexte(texte);
        commentaire.setDateCommentaire(LocalDateTime.now());

        commentaireService.creerCommentaire(commentaire);

        return "redirect:/cours/" + id + "/commentaires";
    }

}
