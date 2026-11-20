package com.example.job;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Job {

	@Id
	@GeneratedValue
	private Long id;
	private String titre;
	private String service;
	private boolean etat;

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getTitre() { return titre; }
	public void setTitre(String titre) { this.titre = titre; }
	public String getService() { return service; }
	public void setService(String service) { this.service = service; }
	public boolean isEtat() { return etat; }
	public void setEtat(boolean etat) { this.etat = etat; }

}
