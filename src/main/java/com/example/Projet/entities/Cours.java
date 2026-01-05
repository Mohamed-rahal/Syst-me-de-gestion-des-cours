package com.example.Projet.entities;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cours")
public class Cours {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private String description;

    @Column(unique = true)
    private String code;

    @ManyToOne
    @JoinColumn(name = "instructeur_id")
    private Utilisateur instructeur;

    @OneToMany(mappedBy = "cours")
    private List<Projet> projets;

    @OneToMany(mappedBy = "cours")
    private List<Commentaire> commentaires;

	public void setId(Long id) {
		this.id = id;
	}

	public void setTitre(String titre) {
		this.titre = titre;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public void setInstructeur(Utilisateur instructeur) {
		this.instructeur = instructeur;
	}

	public void setProjets(List<Projet> projets) {
		this.projets = projets;
	}

	public void setCommentaires(List<Commentaire> commentaires) {
		this.commentaires = commentaires;
	}

	public Long getId() {
		return id;
	}

	public String getTitre() {
		return titre;
	}

	public String getDescription() {
		return description;
	}

	public String getCode() {
		return code;
	}

	public Utilisateur getInstructeur() {
		return instructeur;
	}

	public List<Projet> getProjets() {
		return projets;
	}

	public List<Commentaire> getCommentaires() {
		return commentaires;
	}

	public List<Utilisateur> getEtudiants() {
		// TODO Auto-generated method stub
		return null;
	}
	
	@ManyToMany
	@JoinTable(
	    name = "cours_etudiants",
	    joinColumns = @JoinColumn(name = "cours_id"),
	    inverseJoinColumns = @JoinColumn(name = "etudiant_id")
	)
	private List<Utilisateur> etudiants = new ArrayList<>();

    
}
