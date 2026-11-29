package com.aya.gestionabsences.service;

import com.aya.gestionabsences.entities.Absence;
import com.aya.gestionabsences.entities.Classe;
import com.aya.gestionabsences.entities.Etudiant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class ServiceTest {

    @Autowired private ClasseService classeService;
    @Autowired private EtudiantService etudiantService;
    @Autowired private AbsenceService absenceService;

    @Test
    void testServices() {
        Classe classe = new Classe();
        classe.setNom("Grande section C");
        classe.setNiveau("Grande");
        classe = classeService.save(classe);

        Etudiant etudiant = new Etudiant();
        etudiant.setNom("Zahraoui");
        etudiant.setPrenom("Mehdi");
        etudiant.setDateNaissance(LocalDate.of(2020, 1, 15));
        etudiant.setClasse(classe);
        etudiant = etudiantService.save(etudiant);

        Absence absence = new Absence();
        absence.setEtudiant(etudiant);
        absence.setDateAbsence(LocalDate.of(2026, 11, 27));
        absence.setJustifiee(false);
        absenceService.save(absence);

        assertEquals(1, etudiantService.getByClasse(classe.getId()).size());
        assertEquals(1, etudiantService.search("zahra").size());
        assertEquals(1, absenceService.compterParEtudiant(etudiant.getId()));
        assertEquals("Mehdi", etudiantService.getById(etudiant.getId()).getPrenom());

        absenceService.delete(absenceService.getByEtudiant(etudiant.getId()).get(0).getId());
        assertEquals(0, absenceService.compterParEtudiant(etudiant.getId()));
    }
}