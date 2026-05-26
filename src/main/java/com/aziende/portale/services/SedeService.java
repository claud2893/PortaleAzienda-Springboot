package com.aziende.portale.services;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import com.aziende.portale.dto.SedeDTO;
import com.aziende.portale.entities.Azienda;
import com.aziende.portale.entities.Sede;
import com.aziende.portale.repositories.AziendaRepository;
import com.aziende.portale.repositories.SedeRepository;

@Service
public class SedeService {
	private SedeRepository sedeRepository;
	private AziendaRepository aziendaRepository;
	
	public SedeService(SedeRepository sedeRepository, AziendaRepository aziendaRepository) {
		this.sedeRepository = sedeRepository;
		this.aziendaRepository = aziendaRepository;
	}
	
	public Sede toEntity(SedeDTO sedeDTO) {
		Sede sede = new Sede();
		sede.setCitta(sedeDTO.getCitta());
		sede.setIndirizzo(sedeDTO.getIndirizzo());
		if (sedeDTO.getAziendaId() != null) {
			Azienda azienda = aziendaRepository.findById(sedeDTO.getAziendaId())
					.orElseThrow(() -> new RuntimeException("Azienda non trovata con id: " + sedeDTO.getAziendaId()));
			sede.setAzienda(azienda);
		}
		return sede;
	}
	
	public SedeDTO toDTO(Sede sede) {
		SedeDTO sedeDTO = new SedeDTO();
		sedeDTO.setId(sede.getId());
		sedeDTO.setCitta(sede.getCitta());
		sedeDTO.setIndirizzo(sede.getIndirizzo());
		if (sede.getAzienda() != null) {
			sedeDTO.setAziendaId(sede.getAzienda().getId());
		}
		return sedeDTO;
	}
	
	public List<SedeDTO> toListDTO(List<Sede> listSedi){
		return listSedi.stream().map(this::toDTO).toList();
	}
	
	public List<SedeDTO> getAll(){
		return toListDTO(sedeRepository.findAll());
	}
	
	public SedeDTO insertSede(SedeDTO sedeDTO) {
		sedeDTO.setId(null);
		Sede sede = toEntity(sedeDTO);
		return toDTO(sedeRepository.save(sede));
	}
	
	public void deleteSede(Long id) {
		sedeRepository.findById(id)
			.orElseThrow(() -> new RuntimeException("Sede non trovata con id: " + id));
		sedeRepository.deleteById(id);
	}
	
	public SedeDTO updateSede(SedeDTO sedeDTO) {
		sedeRepository.findById(sedeDTO.getId())
			.orElseThrow(() -> new NoSuchElementException("Sede non trovata con id: " + sedeDTO.getId()));
		sedeRepository.save(toEntity(sedeDTO));
		return sedeDTO;
	}
	
	public List<SedeDTO> getSediByAziendaId(Long aziendaId) {
		Azienda azienda = aziendaRepository.findById(aziendaId)
			.orElseThrow(() -> new NoSuchElementException("Azienda non trovata con id: " + aziendaId));
		return toListDTO(azienda.getListSedi());
	}
}
