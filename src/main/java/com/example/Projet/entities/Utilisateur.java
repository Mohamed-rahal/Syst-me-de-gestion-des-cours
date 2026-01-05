package com.example.Projet.entities;


import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "utilisateur")
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;

    @Column(unique = true)
    private String email;
    @Column(nullable = true)
    private Double salaire;


    @Column(name = "motdepasse", nullable = false)
    private String motDePasse;

    @Enumerated(EnumType.STRING)
    private RoleUtilisateur role;

    // Relations
    @OneToMany(mappedBy = "instructeur")
    private List<Cours> coursEnseignes;
    @ManyToMany(mappedBy = "etudiants")
    private List<Cours> cours;

    @OneToMany(mappedBy = "instructeur")
    private List<Projet> projetsEnseignes;

    @OneToMany(mappedBy = "etudiant")
    private List<SoumissionEtudiant> soumissions;

    @OneToMany(mappedBy = "auteur")
    private List<Commentaire> commentaires;

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

    // Getters et Setters
	public Long getId() {
	    return id;
	}

	public String getEmail() {
	    return email;
	}

	public RoleUtilisateur getRole() {
	    return role;
	}
	public Double getSalaire() {
	    return salaire;
	}

	public void setSalaire(Double salaire) {
	    this.salaire = salaire;
	}

	public void setRole(RoleUtilisateur role) { this.role = role; }
	public void setId(Long id) { this.id = id; }
	public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
	public String getMotDePasse() {
	    return motDePasse;
	}

	public void setEmail(String email) { this.email = email; }

}
