package com.aziende.portale.services;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import com.aziende.portale.dto.ProgettoDTO;
import com.aziende.portale.entities.Azienda;
import com.aziende.portale.entities.Dipendente;
import com.aziende.portale.entities.Progetto;
import com.aziende.portale.entities.Sede;
import com.aziende.portale.repositories.AziendaRepository;
import com.aziende.portale.repositories.ProgettoRepository;

@Service
public class ProgettoService {
	private ProgettoRepository progettoRepository;
	private AziendaRepository aziendaRepository;

	public ProgettoService(ProgettoRepository progettoRepository, AziendaRepository aziendaRepository) {
		this.progettoRepository = progettoRepository;
		this.aziendaRepository = aziendaRepository;
	}
	
	public Progetto toEntity (ProgettoDTO progettoDTO) {
		Progetto progetto = new Progetto();
		progetto.setNome(progettoDTO.getNome());
		progetto.setDurataGG(progettoDTO.getDurataGG());
		progetto.setCliente(progettoDTO.getCliente());
		return progetto;
	}
	
	public ProgettoDTO toDTO (Progetto progetto) {
		ProgettoDTO progettoDTO = new ProgettoDTO();
		progettoDTO.setId(progetto.getId());
		progettoDTO.setNome(progetto.getNome());
		progettoDTO.setDurataGG(progetto.getDurataGG());
		progettoDTO.setCliente(progetto.getCliente());
		return progettoDTO;
	}
	
	public List<ProgettoDTO> toListDTO(List<Progetto> listProgetti){
		return listProgetti.stream().map(this::toDTO).toList();
	}
	
	public List<ProgettoDTO> getAll(){
		return toListDTO(progettoRepository.findAll());
	}
	
	public ProgettoDTO insert(ProgettoDTO progettoDTO) {
		Progetto progetto = toEntity(progettoDTO);
		progetto = progettoRepository.save(progetto);
		return toDTO(progetto);
	}
	
	public ProgettoDTO update(ProgettoDTO progettoDTO) {
		Progetto progetto = progettoRepository.findById(progettoDTO.getId()).orElseThrow();
		progetto.setNome(progettoDTO.getNome());
		progetto.setDurataGG(progettoDTO.getDurataGG());
		progetto.setCliente(progettoDTO.getCliente());
		progetto = progettoRepository.save(progetto);
		return toDTO(progetto);
	}
	
	public void delete(Long id) {
		progettoRepository.findById(id)
		.orElseThrow(()-> new NoSuchElementException("Progetto non trovato con id: " + id));
		progettoRepository.deleteById(id);
	}
	
	public List<ProgettoDTO> getProgettiPerAzienda(Long aziendaId) {
		Azienda azienda = aziendaRepository.findById(aziendaId)
			.orElseThrow(() -> new NoSuchElementException("Azienda non trovata con id: " + aziendaId));
		List<ProgettoDTO> progetti = new ArrayList<>();
		for (Sede sede : azienda.getListSedi()) {
			for (Dipendente dipendente : sede.getListDipendenti()) {
				for (Progetto progetto : dipendente.getProgettiAssegnati()) {
					progetti.add(toDTO(progetto));
				}
			}
		}
		return progetti;
	}
	
	public List<ProgettoDTO> filtraProgettiPerNomeJPA (String nome)	{
		List<Progetto> listaFiltrata = progettoRepository.findItemsByNomeContainingIgnoreCase(nome); //metodo di query del database: restituzione del risultato da database
		return toListDTO(listaFiltrata);
	}
	
	public List<ProgettoDTO> filtraProgettiPerNomeStream(String nome)	{
		List<Progetto> listaFiltrata = progettoRepository.findAll().stream()
				.filter(progetto -> progetto.getNome().toLowerCase().contains(nome.toLowerCase()))
				.toList(); //metodo di filtraggio lato JAVA su singolo elemento filtrato - piu' adatto per piccole porzioni di dati
		return toListDTO(listaFiltrata);
		// Programmazione funzionale con arrow function
	}
}
