package com.aya.gestionabsences.service.impl;

import com.aya.gestionabsences.entities.Classe;
import com.aya.gestionabsences.repository.ClasseRepository;
import com.aya.gestionabsences.service.ClasseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ClasseServiceImpl implements ClasseService {

    @Autowired
    private ClasseRepository classeRepository;

    @Override
    public List<Classe> getAll() {
        return classeRepository.findAll();
    }

    @Override
    public Classe getById(Long id) {
        return classeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Classe introuvable : " + id));
    }

    @Override
    public Classe save(Classe classe) {
        return classeRepository.save(classe);
    }

    @Override
    public void delete(Long id) {
        classeRepository.deleteById(id);
    }
}