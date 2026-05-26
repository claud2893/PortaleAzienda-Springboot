package com.aziende.portale.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aziende.portale.entities.Progetto;

public interface ProgettoRepository extends JpaRepository<Progetto, Long> {
	public List<Progetto> findItemsByNomeContainingIgnoreCase(String nome);
}
