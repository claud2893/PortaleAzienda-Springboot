package com.aziende.portale.dto;

public class ProgettoDTO {
	private Long id;
	private String nome;
	private int durataGG;
	private String cliente;

	public ProgettoDTO() {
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

}
