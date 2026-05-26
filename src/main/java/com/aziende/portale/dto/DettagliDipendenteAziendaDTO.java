package com.aziende.portale.dto;

public class DettagliDipendenteAziendaDTO {
	private Long id_dipendente;
	private String nome_dipendente;
	private String cognome_dipendente;
	private int anni_esperienza;
	private String nome_azienda;
	private String citta_sede;
	private String indirizzo_sede;
	
	public DettagliDipendenteAziendaDTO() {
	}

	public Long getId_dipendente() {
		return id_dipendente;
	}

	public void setId_dipendente(Long id_dipendente) {
		this.id_dipendente = id_dipendente;
	}

	public String getNome_dipendente() {
		return nome_dipendente;
	}

	public void setNome_dipendente(String nome_dipendente) {
		this.nome_dipendente = nome_dipendente;
	}

	public String getCognome_dipendente() {
		return cognome_dipendente;
	}

	public void setCognome_dipendente(String cognome_dipendente) {
		this.cognome_dipendente = cognome_dipendente;
	}

	public int getAnni_esperienza() {
		return anni_esperienza;
	}

	public void setAnni_esperienza(int anni_esperienza) {
		this.anni_esperienza = anni_esperienza;
	}

	public String getNome_azienda() {
		return nome_azienda;
	}

	public void setNome_azienda(String nome_azienda) {
		this.nome_azienda = nome_azienda;
	}

	public String getCitta_sede() {
		return citta_sede;
	}

	public void setCitta_sede(String citta_sede) {
		this.citta_sede = citta_sede;
	}

	public String getIndirizzo_sede() {
		return indirizzo_sede;
	}

	public void setIndirizzo_sede(String indirizzo_sede) {
		this.indirizzo_sede = indirizzo_sede;
	}
	
}
