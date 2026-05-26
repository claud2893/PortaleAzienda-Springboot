package com.aziende.portale.entities;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name= "dipendente")
public class Dipendente {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String nome;
	private String cognome;
	private int anniEsperienza;
	
	@ManyToOne
	@JoinColumn(name = "sede_id")
	private Sede sede;
	
	@ManyToMany
	@JoinTable(
	    name = "dipendente_progetto",
	    joinColumns = @JoinColumn(name = "dipendente_id"),
	    inverseJoinColumns = @JoinColumn(name = "progetto_id")
	)
	private Set<Progetto> progettiAssegnati = new HashSet<>();
	
	public Dipendente() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	public int getAnniEsperienza() {
		return anniEsperienza;
	}

	public void setAnniEsperienza(int anniEsperienza) {
		this.anniEsperienza = anniEsperienza;
	}

	public Sede getSede() {
		return sede;
	}

	public void setSede(Sede sede) {
		this.sede = sede;
	}

	public Set<Progetto> getProgettiAssegnati() {
		return progettiAssegnati;
	}

	public void setProgettiAssegnati(Set<Progetto> progettiAssegnati) {
		this.progettiAssegnati = progettiAssegnati;
	}
	
}
