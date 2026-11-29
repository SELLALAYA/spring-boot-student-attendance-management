package com.aya.gestionabsences.repository;

import com.aya.gestionabsences.entities.Absence;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface AbsenceRepository extends JpaRepository<Absence, Long> {

    List<Absence> findByEtudiantId(Long etudiantId);

    List<Absence> findByDateAbsence(LocalDate date);

    List<Absence> findByDateAbsenceBetween(LocalDate debut, LocalDate fin);

    long countByEtudiantId(Long etudiantId);
}