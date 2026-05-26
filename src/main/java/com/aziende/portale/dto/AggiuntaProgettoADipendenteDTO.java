package com.aziende.portale.dto;

public class AggiuntaProgettoADipendenteDTO {
	private Long dipendenteId;
	private Long progettoId;

	public AggiuntaProgettoADipendenteDTO() {
	}

	public Long getDipendenteId() {
		return dipendenteId;
	}

	public void setDipendenteId(Long dipendenteId) {
		this.dipendenteId = dipendenteId;
	}

	public Long getProgettoId() {
		return progettoId;
	}

	public void setProgettoId(Long progettoId) {
		this.progettoId = progettoId;
	}

}
