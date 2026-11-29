package com.aya.gestionabsences.service;

import com.aya.gestionabsences.entities.Absence;
import java.time.LocalDate;
import java.util.List;

public interface AbsenceService {
    List<Absence> getAll();
    Absence getById(Long id);
    Absence save(Absence absence);
    void delete(Long id);
    List<Absence> getByEtudiant(Long etudiantId);
    List<Absence> getByDate(LocalDate date);
    List<Absence> getEntreDates(LocalDate debut, LocalDate fin);
    long compterParEtudiant(Long etudiantId);
}