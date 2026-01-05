package com.example.Projet.controllers;

import com.example.Projet.entities.RoleUtilisateur;
import com.example.Projet.entities.Utilisateur;
import com.example.Projet.services.UtilisateurService;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.crypto.password.PasswordEncoder;

@Controller
public class LoginController {

    private final UtilisateurService utilisateurService;

    private final PasswordEncoder passwordEncoder;

    public LoginController(UtilisateurService utilisateurService,
                           PasswordEncoder passwordEncoder) {
        this.utilisateurService = utilisateurService;
        this.passwordEncoder = passwordEncoder;
    }

    // Affichage du formulaire
    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }


    @PostMapping("/login")
    public String loginSubmit(@RequestParam("email") String email,
                              @RequestParam("motDePasse") String motDePasse,
                              Model model,
                              HttpSession session) {  // <-- ajouter HttpSession

        Utilisateur user = utilisateurService.getUtilisateurByEmail(email).orElse(null);

        if (user == null ||
        	    !passwordEncoder.matches(motDePasse, user.getMotDePasse())) {

        	    model.addAttribute("error", "Email ou mot de passe incorrect");
        	    return "login";
        	}

        // Stocker l'utilisateur connecté dans la session
        session.setAttribute("utilisateur", user);

        // Redirection selon rôle
        if (user.getRole() == RoleUtilisateur.ADMINISTRATEUR) {
            return "redirect:/admin/dashboard";
        } else if (user.getRole() == RoleUtilisateur.ETUDIANT) {
            return "redirect:/dashboard_etudiant";
        } else if (user.getRole() == RoleUtilisateur.INSTRUCTEUR) {
            return "redirect:/dashboard_instructeur";
        }

        model.addAttribute("error", "Rôle inconnu");
        return "login";
    }

}
