package com.aziende.portale.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aziende.portale.dto.AggiuntaProgettoADipendenteDTO;
import com.aziende.portale.dto.DettagliDipendenteAziendaDTO;
import com.aziende.portale.dto.DipendenteDTO;
import com.aziende.portale.services.DipendenteService;

@RestController
@RequestMapping("/dipendente")
public class DipendenteController {
	private DipendenteService dipendenteService;
	
	public DipendenteController(DipendenteService dipendenteService) {
		this.dipendenteService = dipendenteService;
	}
	
	@PostMapping("/nuovo")
	public DipendenteDTO insertDipendente(@RequestBody DipendenteDTO dipendente) {
		return dipendenteService.insertDipendente(dipendente);
	}
	
	@GetMapping("/lista")
	public List<DipendenteDTO> getAllDipendenti(){
		return dipendenteService.getAll();
	}
	
	@PutMapping("/modifica")
	public DipendenteDTO updateDipendente(@RequestBody DipendenteDTO dipendente) {
		return dipendenteService.updateDipendente(dipendente);
	}
	
	@DeleteMapping("/elimina/{id}")
	public void deleteDipendente(@PathVariable Long id) {
		dipendenteService.deleteDipendente(id);
	}
	
	@GetMapping("/listaSede/{id}")
	public List<DipendenteDTO> getDipendentiBySede(@PathVariable Long id){
		return dipendenteService.getDipendentiBySedeId(id);
	}
	
	@GetMapping("/listaAzienda/{id}")
	public List<DettagliDipendenteAziendaDTO> getDipendentiByAzienda(@PathVariable Long id){
		return dipendenteService.getDipendentiByAziendaId(id);
	}	
	
	@PostMapping("/aggiungiProgetto")
	public void aggiungiProgettoADipendente(@RequestBody AggiuntaProgettoADipendenteDTO dto) {
		dipendenteService.aggiuntaProgettoADipendente(dto);
	}
	
}
