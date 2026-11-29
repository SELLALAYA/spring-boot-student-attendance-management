package com.aya.gestionabsences.repository;

import com.aya.gestionabsences.entities.Absence;
import com.aya.gestionabsences.entities.Classe;
import com.aya.gestionabsences.entities.Etudiant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Commit;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Transactional
@Commit   // garde les donnees dans la base (pas de rollback)
class InsertDataTest {

    @Autowired private ClasseRepository classeRepository;
    @Autowired private EtudiantRepository etudiantRepository;
    @Autowired private AbsenceRepository absenceRepository;

    @Test
    void insererDonnees() {
        // ---- Classes ----
        Classe petite = classeRepository.save(creerClasse("Petite section A", "Petite"));
        Classe moyenne = classeRepository.save(creerClasse("Moyenne section B", "Moyenne"));

        // ---- Etudiants ----
        Etudiant sara = etudiantRepository.save(creerEtudiant(
                "Alami", "Sara", LocalDate.of(2021, 5, 10), "Alami Karim", "0600000001", petite));
        Etudiant yassine = etudiantRepository.save(creerEtudiant(
                "Benani", "Yassine", LocalDate.of(2021, 8, 22), "Benani Hamid", "0600000002", petite));
        Etudiant lina = etudiantRepository.save(creerEtudiant(
                "Idrissi", "Lina", LocalDate.of(2020, 3, 14), "Idrissi Nadia", "0600000003", moyenne));
        Etudiant omar = etudiantRepository.save(creerEtudiant(
                "Tazi", "Omar", LocalDate.of(2020, 11, 2), "Tazi Said", "0600000004", moyenne));

        // ---- Absences ----
        absenceRepository.save(creerAbsence(sara, LocalDate.of(2026, 11, 20), true, "Maladie"));
        absenceRepository.save(creerAbsence(sara, LocalDate.of(2026, 11, 25), false, null));
        absenceRepository.save(creerAbsence(yassine, LocalDate.of(2026, 11, 21), true, "Rendez-vous medical"));
        absenceRepository.save(creerAbsence(lina, LocalDate.of(2026, 11, 24), false, null));
        absenceRepository.save(creerAbsence(omar, LocalDate.of(2026, 11, 26), true, "Voyage familial"));

        // ---- Verifications ----
        assertEquals(2, absenceRepository.countByEtudiantId(sara.getId()));
        assertEquals(2, etudiantRepository.findByClasseId(petite.getId()).size());
    }

    private Classe creerClasse(String nom, String niveau) {
        Classe c = new Classe();
        c.setNom(nom);
        c.setNiveau(niveau);
        return c;
    }

    private Etudiant creerEtudiant(String nom, String prenom, LocalDate naissance,
                                   String nomParent, String telParent, Classe classe) {
        Etudiant e = new Etudiant();
        e.setNom(nom);
        e.setPrenom(prenom);
        e.setDateNaissance(naissance);
        e.setNomParent(nomParent);
        e.setTelParent(telParent);
        e.setClasse(classe);
        return e;
    }

    private Absence creerAbsence(Etudiant etudiant, LocalDate date, boolean justifiee, String motif) {
        Absence a = new Absence();
        a.setEtudiant(etudiant);
        a.setDateAbsence(date);
        a.setJustifiee(justifiee);
        a.setMotif(motif);
        return a;
    }
}