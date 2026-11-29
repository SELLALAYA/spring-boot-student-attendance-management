package com.aya.gestionabsences.service;

import com.aya.gestionabsences.entities.Etudiant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
@Commit   // valide la suppression dans la base (pas de rollback)
class DeleteDataTest {

    @Autowired private EtudiantService etudiantService;
    @Autowired private AbsenceService absenceService;

    @Test
    void supprimerEtudiantTazi() {
        List<Etudiant> trouves = etudiantService.search("Tazi");
        assertFalse(trouves.isEmpty(), "Aucun etudiant 'Tazi' : lance d'abord InsertDataTest");

        Long id = trouves.get(0).getId();
        etudiantService.delete(id);

        assertEquals(0, absenceService.compterParEtudiant(id));
        assertTrue(etudiantService.search("Tazi").isEmpty());
    }
}