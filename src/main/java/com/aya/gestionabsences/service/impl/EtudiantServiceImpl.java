package com.aya.gestionabsences.service.impl;

import com.aya.gestionabsences.entities.Etudiant;
import com.aya.gestionabsences.repository.EtudiantRepository;
import com.aya.gestionabsences.service.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EtudiantServiceImpl implements EtudiantService {

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Override
    public List<Etudiant> getAll() {
        return etudiantRepository.findAll();
    }

    @Override
    public Etudiant getById(Long id) {
        return etudiantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Etudiant introuvable : " + id));
    }

    @Override
    public Etudiant save(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public void delete(Long id) {
        etudiantRepository.deleteById(id);
    }

    @Override
    public List<Etudiant> getByClasse(Long classeId) {
        return etudiantRepository.findByClasseId(classeId);
    }

    @Override
    public List<Etudiant> search(String motCle) {
        return etudiantRepository
                .findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(motCle, motCle);
    }
}