package com.trainapp.model;

import javax.persistence.*;

@Entity
@Table(name = "billets")
public class Billet {
    @Id @GeneratedValue
    private int id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Trajet trajet;

    private String statut; // acheté, utilisé, annulé

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Trajet getTrajet() {
		return trajet;
	}

	public void setTrajet(Trajet trajet) {
		this.trajet = trajet;
	}

	public String getStatut() {
		return statut;
	}

	public void setStatut(String statut) {
		this.statut = statut;
	}

	private String classe;
	private String preferences;

	public String getClasse() {
	    return classe;
	}

	public void setClasse(String classe) {
	    this.classe = classe;
	}

	public String getPreferences() {
	    return preferences;
	}

	public void setPreferences(String preferences) {
	    this.preferences = preferences;
	}

    
}
