package com.aziende.portale.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "sede")
public class Sede {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String citta;
	private String indirizzo;

	@OneToMany(mappedBy = "sede")
	private List<Dipendente> listDipendenti = new ArrayList<Dipendente>();
	
	@ManyToOne
	@JoinColumn(name = "azienda_id")
	private Azienda azienda;
	
	public Sede() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCitta() {
		return citta;
	}

	public void setCitta(String citta) {
		this.citta = citta;
	}

	public String getIndirizzo() {
		return indirizzo;
	}

	public void setIndirizzo(String indirizzo) {
		this.indirizzo = indirizzo;
	}
	
	
	public List<Dipendente> getListDipendenti() {
		return listDipendenti;
	}

	public void setListDipendenti(List<Dipendente> listDipendenti) {
		this.listDipendenti = listDipendenti;
	}

	public Azienda getAzienda() {
		return azienda;
	}

	public void setAzienda(Azienda azienda) {
		this.azienda = azienda;
	}
}
