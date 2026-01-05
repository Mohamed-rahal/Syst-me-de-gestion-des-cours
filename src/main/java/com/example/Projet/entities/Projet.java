package com.example.Projet.entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "projet")
public class Projet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;
    // NOTEZ BIEN : "datelimite" SANS underscore
    @Column(name = "datelimite", nullable = false)
    private LocalDate dateLimite;
    @ManyToOne
    @JoinColumn(name = "cours_id")
    private Cours cours;

    @ManyToOne
    @JoinColumn(name = "instructeur_id")
    private Utilisateur instructeur;

    @OneToMany(mappedBy = "projet")
    private List<SoumissionEtudiant> soumissions;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitre() {
		return titre;
	}

	public void setTitre(String titre) {
		this.titre = titre;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public LocalDate getDateLimite() {
		return dateLimite;
	}

	public void setDateLimite(LocalDate dateLimite) {
		this.dateLimite = dateLimite;
	}

	public Cours getCours() {
		return cours;
	}

	public void setCours(Cours cours) {
		this.cours = cours;
	}

	public Utilisateur getInstructeur() {
		return instructeur;
	}

	public void setInstructeur(Utilisateur instructeur) {
		this.instructeur = instructeur;
	}

	public List<SoumissionEtudiant> getSoumissions() {
		return soumissions;
	}

	public void setSoumissions(List<SoumissionEtudiant> soumissions) {
		this.soumissions = soumissions;
	}}
