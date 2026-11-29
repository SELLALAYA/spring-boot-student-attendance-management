package com.aya.gestionabsences.service;

import com.aya.gestionabsences.entities.Classe;
import java.util.List;

public interface ClasseService {
    List<Classe> getAll();
    Classe getById(Long id);
    Classe save(Classe classe);
    void delete(Long id);
}