package com.aziende.portale.services;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import com.aziende.portale.dto.DipendenteDTO;
import com.aziende.portale.dto.AggiuntaProgettoADipendenteDTO;
import com.aziende.portale.dto.DettagliDipendenteAziendaDTO;
import com.aziende.portale.entities.Azienda;
import com.aziende.portale.entities.Dipendente;
import com.aziende.portale.entities.Progetto;
import com.aziende.portale.entities.Sede;
import com.aziende.portale.repositories.AziendaRepository;
import com.aziende.portale.repositories.DipendenteRepository;
import com.aziende.portale.repositories.ProgettoRepository;
import com.aziende.portale.repositories.SedeRepository;

@Service
public class DipendenteService {
	private DipendenteRepository dipendenteRepository;
	private SedeRepository sedeRepository;
	private AziendaRepository aziendaRepository;
	private ProgettoRepository progettoRepository;
	
	public DipendenteService(DipendenteRepository dipendenteRepository, SedeRepository sedeRepository, AziendaRepository aziendaRepository, ProgettoRepository progettoRepository) {
		this.dipendenteRepository = dipendenteRepository;
		this.sedeRepository = sedeRepository;
		this.aziendaRepository = aziendaRepository;
		this.progettoRepository = progettoRepository;
	}
	
	public Dipendente toEntity (DipendenteDTO dipendenteDTO) {
		Dipendente dipendente = new Dipendente();
		dipendente.setNome(dipendenteDTO.getNome());
		dipendente.setCognome(dipendenteDTO.getCognome());
		dipendente.setAnniEsperienza(dipendenteDTO.getAnniEsperienza());
		if (dipendenteDTO.getSedeId() != null) {
			Sede sede = sedeRepository.findById(dipendenteDTO.getSedeId())
					.orElseThrow(() -> new NoSuchElementException("Sede non trovata con id: " + dipendenteDTO.getSedeId()));
			dipendente.setSede(sede);
		}
		return dipendente;
	}
	
	public DipendenteDTO toDTO (Dipendente dipendente) {
		DipendenteDTO dipendenteDTO = new DipendenteDTO();
		dipendenteDTO.setId(dipendente.getId());
		dipendenteDTO.setNome(dipendente.getNome());
		dipendenteDTO.setCognome(dipendente.getCognome());
		dipendenteDTO.setAnniEsperienza(dipendente.getAnniEsperienza());
		if (dipendente.getSede() != null) {
			dipendenteDTO.setSedeId(dipendente.getSede().getId());
		}
		return dipendenteDTO;
	}
	
	public List<DipendenteDTO> toListDTO(List<Dipendente> listDipendenti){
		return listDipendenti.stream().map(this::toDTO).toList();
	}
	
	public List<DipendenteDTO> getAll(){
		return toListDTO(dipendenteRepository.findAll());
	}
	
	public DipendenteDTO insertDipendente(DipendenteDTO dipendenteDTO) {
		dipendenteDTO.setId(null);
		Dipendente dipendente = toEntity(dipendenteDTO);
		return toDTO(dipendenteRepository.save(dipendente));
	}
	
	public void deleteDipendente(Long id) {
		dipendenteRepository.findById(id)
			.orElseThrow(() -> new NoSuchElementException("Dipendente non trovato con id: " + id));
		dipendenteRepository.deleteById(id);
	}
	
	public DipendenteDTO updateDipendente(DipendenteDTO dipendenteDTO) {
		dipendenteRepository.findById(dipendenteDTO.getId())
			.orElseThrow(() -> new NoSuchElementException("Dipendente non trovato con id: " + dipendenteDTO.getId()));
		dipendenteRepository.save(toEntity(dipendenteDTO));
		return dipendenteDTO;
	}
	
	public List<DipendenteDTO> getDipendentiBySedeId(Long sedeId){
		Sede sede = sedeRepository.findById(sedeId)
				.orElseThrow(() -> new NoSuchElementException("Sede non trovata con id: " + sedeId));
		return toListDTO(sede.getListDipendenti());
	}
	
	public List<DettagliDipendenteAziendaDTO> getDipendentiByAziendaId(Long aziendaId){
		List<DettagliDipendenteAziendaDTO> listaDipendentiAzienda = new ArrayList<>();
		Azienda azienda = aziendaRepository.findById(aziendaId)
				.orElseThrow(() -> new NoSuchElementException("Azienda non trovata con id: " + aziendaId));
		for (Sede sede : azienda.getListSedi()) {
			for (Dipendente dipendente : sede.getListDipendenti()) {
				DettagliDipendenteAziendaDTO dto = new DettagliDipendenteAziendaDTO();
				dto.setId_dipendente(dipendente.getId());
				dto.setNome_dipendente(dipendente.getNome());
				dto.setCognome_dipendente(dipendente.getCognome());
				dto.setAnni_esperienza(dipendente.getAnniEsperienza());
				dto.setNome_azienda(azienda.getNome());
				dto.setCitta_sede(sede.getCitta());
				dto.setIndirizzo_sede(sede.getIndirizzo());
				listaDipendentiAzienda.add(dto);
			}
		}
		return listaDipendentiAzienda;
	}
	
	public void aggiuntaProgettoADipendente(AggiuntaProgettoADipendenteDTO datiAggiunta) {
		Progetto progetto = progettoRepository.findById(datiAggiunta.getProgettoId())
				.orElseThrow(() -> new NoSuchElementException("Progetto non trovato con id: " + datiAggiunta.getProgettoId()));
		Dipendente dipendente = dipendenteRepository.findById(datiAggiunta.getDipendenteId())
				.orElseThrow(() -> new NoSuchElementException("Dipendente non trovato con id: " + datiAggiunta.getDipendenteId()));
		int tempoTotale = 0;
		for (Progetto p : dipendente.getProgettiAssegnati()) {
			tempoTotale += p.getDurataGG();
		}
		if (tempoTotale + progetto.getDurataGG() > 30) {
			throw new IllegalStateException("Il dipendente non può essere assegnato a questo progetto perché supererebbe il limite di 30 giorni.");
		} else if (dipendente.getProgettiAssegnati().size() +1 > 3) {
			throw new IllegalStateException("Il dipendente non può essere assegnato a questo progetto perché supererebbe il limite di 3 progetti contemporaneamente.");
		} else {
			dipendente.getProgettiAssegnati().add(progetto);
			dipendenteRepository.save(dipendente);
		}
	}
		
}
