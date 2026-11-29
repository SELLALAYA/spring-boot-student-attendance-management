package com.aya.gestionabsences.service;

import com.aya.gestionabsences.entities.Etudiant;
import java.util.List;

public interface EtudiantService {
    List<Etudiant> getAll();
    Etudiant getById(Long id);
    Etudiant save(Etudiant etudiant);
    void delete(Long id);
    List<Etudiant> getByClasse(Long classeId);
    List<Etudiant> search(String motCle);
}