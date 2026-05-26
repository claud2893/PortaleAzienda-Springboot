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

import com.aziende.portale.dto.SedeDTO;
import com.aziende.portale.services.SedeService;

@RestController
@RequestMapping("/sede")
public class SedeController {
	private SedeService sedeService;
	
	public SedeController(SedeService sedeService) {
		this.sedeService = sedeService;
	}
	
	@PostMapping("/nuovo")
	public SedeDTO insertSede(@RequestBody SedeDTO sede) {
		return sedeService.insertSede(sede);
	}
	
	@GetMapping("/lista")
	public List<SedeDTO> getAllSedi(){
		return sedeService.getAll();
	}
	
	@PutMapping("/modifica")
	public SedeDTO updateSede(@RequestBody SedeDTO sede) {
		return sedeService.updateSede(sede);
	}
	
	@DeleteMapping("/elimina/{id}")
	public void deleteSede(@PathVariable Long id) {
		sedeService.deleteSede(id);
	}
	
	@GetMapping("/listaAzienda/{id}")
	public List<SedeDTO> getSediByAzienda(@PathVariable Long id){
		return sedeService.getSediByAziendaId(id);
	}

}
