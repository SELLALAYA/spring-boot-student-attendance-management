package com.aya.gestionabsences.service.impl;

import com.aya.gestionabsences.entities.Absence;
import com.aya.gestionabsences.repository.AbsenceRepository;
import com.aya.gestionabsences.service.AbsenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class AbsenceServiceImpl implements AbsenceService {

    @Autowired
    private AbsenceRepository absenceRepository;

    @Override
    public List<Absence> getAll() {
        return absenceRepository.findAll();
    }

    @Override
    public Absence getById(Long id) {
        return absenceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Absence introuvable : " + id));
    }

    @Override
    public Absence save(Absence absence) {
        return absenceRepository.save(absence);
    }

    @Override
    public void delete(Long id) {
        absenceRepository.deleteById(id);
    }

    @Override
    public List<Absence> getByEtudiant(Long etudiantId) {
        return absenceRepository.findByEtudiantId(etudiantId);
    }

    @Override
    public List<Absence> getByDate(LocalDate date) {
        return absenceRepository.findByDateAbsence(date);
    }

    @Override
    public List<Absence> getEntreDates(LocalDate debut, LocalDate fin) {
        return absenceRepository.findByDateAbsenceBetween(debut, fin);
    }

    @Override
    public long compterParEtudiant(Long etudiantId) {
        return absenceRepository.countByEtudiantId(etudiantId);
    }
}