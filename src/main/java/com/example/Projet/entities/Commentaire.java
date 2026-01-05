package com.example.Projet.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "commentaire")
public class Commentaire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String texte;

    private LocalDateTime dateCommentaire;

    @ManyToOne
    @JoinColumn(name = "auteur_id")
    private Utilisateur auteur;

    public void setAuteur(Utilisateur auteur) {
		this.auteur = auteur;
	}

	@ManyToOne
    @JoinColumn(name = "soumission_id", nullable = true)
    private SoumissionEtudiant soumission;

    @ManyToOne
    @JoinColumn(name = "cours_id", nullable = true)
    private Cours cours;

	public LocalDateTime getDateCommentaire() {
		return dateCommentaire;
	}

	public void setDateCommentaire(LocalDateTime dateCommentaire) {
		this.dateCommentaire = dateCommentaire;
	}

	public String getTexte() {
		return texte;
	}

	public void setTexte(String texte) {
		this.texte = texte;
	}

	public Long getId() {
		return id;
	}

	public Utilisateur getAuteur() {
		return auteur;
	}

	public SoumissionEtudiant getSoumission() {
		return soumission;
	}

	public Cours getCours() {
		return cours;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setSoumission(SoumissionEtudiant soumission) {
		this.soumission = soumission;
	}

	public void setCours(Cours cours) {
		this.cours = cours;
	}

    // Getters et Setters
}
