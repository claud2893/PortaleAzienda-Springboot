package com.aziende.portale.entities;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "progetto")
public class Progetto {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String nome;
	private int durataGG;
	private String cliente;
	
	@ManyToMany(mappedBy = "progettiAssegnati")
	private Set<Dipendente> dipendentiAssegnati = new HashSet<>();
	
	public Progetto() {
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

	public int getDurataGG() {
		return durataGG;
	}

	public void setDurataGG(int durataGG) {
		this.durataGG = durataGG;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public Set<Dipendente> getDipendentiAssegnati() {
		return dipendentiAssegnati;
	}

	public void setDipendentiAssegnati(Set<Dipendente> dipendentiAssegnati) {
		this.dipendentiAssegnati = dipendentiAssegnati;
	}
	
}
