package com.aya.gestionabsences.controller;

import com.aya.gestionabsences.entities.Classe;
import com.aya.gestionabsences.service.ClasseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/classes")
public class ClasseController {

    @Autowired
    private ClasseService classeService;

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("classes", classeService.getAll());
        return "classes/list";
    }

    @GetMapping("/nouvelle")
    public String nouvelle(Model model) {
        model.addAttribute("classe", new Classe());
        return "classes/form";
    }

    @GetMapping("/modifier/{id}")
    public String modifier(@PathVariable Long id, Model model) {
        model.addAttribute("classe", classeService.getById(id));
        return "classes/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Classe classe) {
        classeService.save(classe);
        return "redirect:/classes";
    }

    @PostMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id) {
        classeService.delete(id);
        return "redirect:/classes";
    }
}