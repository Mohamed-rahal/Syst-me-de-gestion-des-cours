package com.example.Projet.controllers;

import com.example.Projet.entities.Cours;
import com.example.Projet.entities.RoleUtilisateur;
import com.example.Projet.entities.Utilisateur;
import com.example.Projet.services.CoursService;
import com.example.Projet.services.UtilisateurService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UtilisateurService utilisateurService;

    private final CoursService coursService;

    public AdminController(UtilisateurService utilisateurService, CoursService coursService) {
        this.utilisateurService = utilisateurService;
        this.coursService = coursService;
    }
    
    @GetMapping("/utilisateurs/check-email")
    @ResponseBody
    public String checkEmail(@RequestParam("email") String email) {
        boolean existe = utilisateurService.emailExiste(email); // méthode à créer dans ton service
        return existe ? "existe" : "ok";
    }
    @GetMapping("/cours/check-code")
    @ResponseBody
    public String checkCodeCours(@RequestParam("code") String code) {
        boolean existe = coursService.codeExiste(code);
        return existe ? "existe" : "ok";
    }


    @PostMapping("/cours/delete/{id}")
    public String deleteCours(@PathVariable Long id) {
        coursService.supprimerCours(id);
        return "redirect:/admin/cours";
    }

    @PostMapping("/utilisateurs/delete/{id}")
    public String deleteUtilisateur(@PathVariable Long id) {
        utilisateurService.supprimerUtilisateur(id);
        return "redirect:/admin/utilisateurs";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("nomAdmin", "Administrateur"); 
        model.addAttribute("nombreUtilisateurs",
                utilisateurService.getAllUtilisateurs().size());
        model.addAttribute("nombreCours",
                coursService.getAllCours().size());

        return "admin/dashboard";
    }


    // Afficher tous les utilisateurs
    @GetMapping("/utilisateurs")
    public String listeUtilisateurs(Model model) {
        model.addAttribute("utilisateurs", utilisateurService.getAllUtilisateurs());
        return "admin/utilisateurs";
    }

    // Formulaire ajout utilisateur
    @GetMapping("/utilisateurs/new")
    public String formUtilisateur(Model model) {
        model.addAttribute("utilisateur", new Utilisateur());
        return "admin/form-utilisateur";
    }

    // Sauvegarder utilisateur
    @PostMapping("/utilisateurs")
    public String saveUtilisateur(@ModelAttribute Utilisateur utilisateur) {

        // Sécurité métier
        if (utilisateur.getRole() != RoleUtilisateur.INSTRUCTEUR) {
            utilisateur.setSalaire(null);
        }

        utilisateurService.creerUtilisateur(utilisateur);
        return "redirect:/admin/utilisateurs";
    }

    @GetMapping("/cours")
    public String listeCours(Model model) {
        model.addAttribute("cours", coursService.getAllCours());
        return "admin/cours"; // template à créer
    }

    @GetMapping("/cours/new")
    public String formCours(Model model) {
        model.addAttribute("cours", new Cours());
        model.addAttribute("instructeurs", utilisateurService.getAllInstructeurs());
        return "admin/form-cours";
    }


    @PostMapping("/cours")
    public String saveCours(@ModelAttribute Cours cours,
                            @RequestParam("instructeurId") Long instructeurId) {

        Utilisateur instr = utilisateurService.getUtilisateurById(instructeurId)
                                               .orElse(null);
        cours.setInstructeur(instr);

        coursService.creerCours(cours);
        return "redirect:/admin/cours";
    }


}
