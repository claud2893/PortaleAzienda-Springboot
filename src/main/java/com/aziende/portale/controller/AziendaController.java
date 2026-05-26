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

import com.aziende.portale.dto.AziendaDTO;
import com.aziende.portale.services.AziendaService;

@RestController
@RequestMapping("/azienda")
public class AziendaController {
	private AziendaService aziendaService;
	
	public AziendaController(AziendaService aziendaService) {
		this.aziendaService = aziendaService;
	}
	
	@PostMapping("/nuovo")
	public AziendaDTO insertAzienda(@RequestBody AziendaDTO azienda) {
		return aziendaService.insertAzienda(azienda);
	}
	
	@GetMapping("/lista")
	public List<AziendaDTO> getAllAziende(){
		return aziendaService.getAll();
	}
	
	@PutMapping("/modifica")
	public AziendaDTO updateAzienda(@RequestBody AziendaDTO azienda) {
		return aziendaService.updateAzienda(azienda);
	}
	
	@DeleteMapping("/elimina/{id}")
	public void deleteAzienda(@PathVariable Long id) {
		aziendaService.deleteAzienda(id);
	}
}
