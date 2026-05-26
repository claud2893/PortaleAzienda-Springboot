package com.aziende.portale.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aziende.portale.entities.Azienda;

public interface AziendaRepository extends JpaRepository<Azienda, Long> {

}
