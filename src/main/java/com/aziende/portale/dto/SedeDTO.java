package com.aziende.portale.dto;

public class SedeDTO {
	private Long id;
	private String citta;
	private String indirizzo;
	private Long aziendaId;
	
	public SedeDTO() {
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

	public Long getAziendaId() {
		return aziendaId;
	}

	public void setAziendaId(Long aziendaId) {
		this.aziendaId = aziendaId;
	}

}
