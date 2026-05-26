package com.aziende.portale.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aziende.portale.entities.Dipendente;

public interface DipendenteRepository extends JpaRepository<Dipendente, Long> {

}
