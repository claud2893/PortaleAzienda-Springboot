package com.aziende.portale.services;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import com.aziende.portale.dto.AziendaDTO;
import com.aziende.portale.entities.Azienda;
import com.aziende.portale.repositories.AziendaRepository;

@Service
public class AziendaService {
	private AziendaRepository aziendaRepository;
	
	public AziendaService(AziendaRepository aziendaRepository) {
		this.aziendaRepository = aziendaRepository;
	}
	
	public Azienda toEntity(AziendaDTO aziendaDTO) {
		Azienda azienda = new Azienda();
		azienda.setNome(aziendaDTO.getNome());
		azienda.setPartitaIva(aziendaDTO.getPartitaIva());
		return azienda;
	}
	
	public AziendaDTO toDTO(Azienda azienda) {
		AziendaDTO aziendaDTO = new AziendaDTO();
		aziendaDTO.setId(azienda.getId());
		aziendaDTO.setNome(azienda.getNome());
		aziendaDTO.setPartitaIva(azienda.getPartitaIva());
		return aziendaDTO;
	}
	
	public List<AziendaDTO> toListDTO(List<Azienda> listAziende){
		return listAziende.stream().map(this::toDTO).toList();
	}
	
	public List<AziendaDTO> getAll(){
		return toListDTO(aziendaRepository.findAll());
	}
	
	public AziendaDTO insertAzienda(AziendaDTO aziendaDTO) {
		aziendaDTO.setId(null);
		Azienda azienda = toEntity(aziendaDTO);
		return toDTO(aziendaRepository.save(azienda));
	}
	
	public void deleteAzienda(Long id) {
		aziendaRepository.findById(id)
			.orElseThrow(() -> new NoSuchElementException("Azienda non trovata con id: " + id));
		aziendaRepository.deleteById(id);
	}
	
	public AziendaDTO updateAzienda(AziendaDTO aziendaDTO) {
		aziendaRepository.findById(aziendaDTO.getId())
			.orElseThrow(() -> new NoSuchElementException("Azienda non trovata con id: " + aziendaDTO.getId()));
		aziendaRepository.save(toEntity(aziendaDTO));
		return aziendaDTO;
	}
	
}
