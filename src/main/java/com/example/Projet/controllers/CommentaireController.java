package com.example.Projet.controllers;

import com.example.Projet.entities.Commentaire;
import com.example.Projet.entities.Cours;
import com.example.Projet.entities.Utilisateur;
import com.example.Projet.services.CommentaireService;
import com.example.Projet.services.CoursService;
import com.example.Projet.services.UtilisateurService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;

import java.time.LocalDateTime;

@Controller
public class CommentaireController {

    private final CommentaireService commentaireService;
    private final CoursService coursService;
    private final UtilisateurService utilisateurService;

    public CommentaireController(CommentaireService commentaireService,
                                 CoursService coursService,
                                 UtilisateurService utilisateurService) {
        this.commentaireService = commentaireService;
        this.coursService = coursService;
        this.utilisateurService = utilisateurService;
    }

    @PostMapping("/instructeur/commentaire")
    public String ajouterCommentaire(@RequestParam Long coursId,
                                     @RequestParam String texte,
                                     @SessionAttribute("utilisateur") Utilisateur auteur) {

        Cours cours = coursService.getCoursById(coursId);

        Commentaire commentaire = new Commentaire();
        commentaire.setCours(cours);
        commentaire.setAuteur(auteur); // l'instructeur connecté
        commentaire.setTexte(texte);
        commentaire.setDateCommentaire(LocalDateTime.now());

        commentaireService.creerCommentaire(commentaire);

        return "redirect:/dashboard_instructeur";
    }

}
