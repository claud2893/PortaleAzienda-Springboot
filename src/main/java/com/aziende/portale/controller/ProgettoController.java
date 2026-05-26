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

import com.aziende.portale.dto.ProgettoDTO;
import com.aziende.portale.services.ProgettoService;

@RestController
@RequestMapping("/progetto")
public class ProgettoController {
	ProgettoService progettoService;
	
	public ProgettoController(ProgettoService progettoService) {
		this.progettoService = progettoService;
	}
	
	@PostMapping("/nuovo")
	public ProgettoDTO insertProgetto(@RequestBody ProgettoDTO progetto) {
		return progettoService.insert(progetto);
	}
	
	@GetMapping("/lista")
	public List<ProgettoDTO> getAllProgetti(){
		return progettoService.getAll();
	}
	
	@PutMapping("/modifica")
	public ProgettoDTO updateProgetto(@RequestBody ProgettoDTO progetto) {
		return progettoService.update(progetto);
	}
	
	@DeleteMapping("/elimina/{id}")
	public void deleteProgetto(@PathVariable Long id) {
		progettoService.delete(id);
	}
	
	@GetMapping("/listaPerAzienda/{id}")
	public List<ProgettoDTO> getProgettiByAzienda(@PathVariable Long id){
		return progettoService.getProgettiPerAzienda(id);
	}
	
	@GetMapping("/listaFiltroNomeStream/{nome}")
	public List<ProgettoDTO> filtraProgettiPerNomeStream(@PathVariable String nome){
		return progettoService.filtraProgettiPerNomeStream(nome);
	}
	
	@GetMapping("/listaFiltroNomeJPA/{nome}")
	public List<ProgettoDTO> filtraProgettiPerNomeJPA(@PathVariable String nome){
		return progettoService.filtraProgettiPerNomeJPA(nome);
	}
}
