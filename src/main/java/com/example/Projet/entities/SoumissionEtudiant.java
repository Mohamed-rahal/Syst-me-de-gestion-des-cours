package com.example.Projet.entities;


import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "soumission_etudiant")
public class SoumissionEtudiant {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "etudiant_id")
    private Utilisateur etudiant;

    @ManyToOne
    @JoinColumn(name = "projet_id")
    private Projet projet;

    private LocalDateTime dateSoumission;

    private String fichierUrl;

    private Double note;

    private String commentairesInstructeur;

    @OneToMany(mappedBy = "soumission")
    private List<Commentaire> commentaires;

    // Getters et Setters
    public void setFichierUrl(String fichierUrl) {
    	this.fichierUrl=fichierUrl;
    	
    }
    public Double getNote() {
        return note;
    }

    public void setNote(Double note) {
        this.note = note;
    }

    public String getCommentairesInstructeur() {
        return commentairesInstructeur;
    }

    public void setCommentairesInstructeur(String commentairesInstructeur) {
        this.commentairesInstructeur = commentairesInstructeur;
    }
    public Utilisateur getEtudiant() {
        return etudiant;
    }

    public void setEtudiant(Utilisateur etudiant) {
        this.etudiant = etudiant;
    }

    public Projet getProjet() {
        return projet;
    }

    public void setProjet(Projet projet) {
        this.projet = projet;
    }
    public LocalDateTime getDateSoumission() {
        return dateSoumission;
    }
    

    public Long getId() {
		return id;
	}
	public String getFichierUrl() {
		return fichierUrl;
	}
	public List<Commentaire> getCommentaires() {
		return commentaires;
	}
	public void setDateSoumission(LocalDateTime dateSoumission) {
        this.dateSoumission = dateSoumission;
    }}
