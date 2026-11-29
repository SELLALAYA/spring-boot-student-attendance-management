package com.aya.gestionabsences.controller;

import com.aya.gestionabsences.entities.Etudiant;
import com.aya.gestionabsences.service.ClasseService;
import com.aya.gestionabsences.service.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/etudiants")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @Autowired
    private ClasseService classeService;

    @GetMapping
    public String liste(@RequestParam(name = "mc", required = false) String mc,
                        @RequestParam(name = "classeId", required = false) Long classeId,
                        Model model) {
        List<Etudiant> etudiants;
        if (mc != null && !mc.isBlank()) {
            etudiants = etudiantService.search(mc);
        } else if (classeId != null) {
            etudiants = etudiantService.getByClasse(classeId);
        } else {
            etudiants = etudiantService.getAll();
        }
        model.addAttribute("etudiants", etudiants);
        model.addAttribute("classes", classeService.getAll());
        model.addAttribute("mc", mc);
        model.addAttribute("classeId", classeId);
        return "etudiants/list";
    }

    @GetMapping("/nouveau")
    public String nouveau(Model model) {
        model.addAttribute("etudiant", new Etudiant());
        model.addAttribute("classes", classeService.getAll());
        return "etudiants/form";
    }

    @GetMapping("/modifier/{id}")
    public String modifier(@PathVariable Long id, Model model) {
        model.addAttribute("etudiant", etudiantService.getById(id));
        model.addAttribute("classes", classeService.getAll());
        return "etudiants/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Etudiant etudiant,
                       @RequestParam(name = "classeId", required = false) Long classeId) {
        if (classeId != null) {
            etudiant.setClasse(classeService.getById(classeId));
        }
        etudiantService.save(etudiant);
        return "redirect:/etudiants";
    }

    @PostMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id) {
        etudiantService.delete(id);
        return "redirect:/etudiants";
    }
}