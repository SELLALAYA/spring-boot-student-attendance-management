package com.aya.gestionabsences.repository;

import com.aya.gestionabsences.entities.Classe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClasseRepository extends JpaRepository<Classe, Long> {
}